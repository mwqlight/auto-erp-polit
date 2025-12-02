/**
 * 性能监控工具函数
 * 用于监控前端应用的性能指标
 */

/**
 * 初始化性能监控
 * 监控关键性能指标如FCP、LCP、FID等
 */
export function initPerformanceMonitoring(): void {
  if ('performance' in window) {
    // 监控关键性能指标
    const observer = new PerformanceObserver((list) => {
      list.getEntries().forEach((entry) => {
        console.log(`性能指标 ${entry.name}: ${entry.startTime}ms`)
        
        // 可以根据需要上报到监控系统
        if (entry.entryType === 'navigation') {
          const navEntry = entry as PerformanceNavigationTiming
          console.log('页面导航性能:', {
            domContentLoaded: navEntry.domContentLoadedEventEnd - navEntry.domContentLoadedEventStart,
            loadComplete: navEntry.loadEventEnd - navEntry.loadEventStart,
            firstPaint: navEntry.domContentLoadedEventEnd - navEntry.navigationStart
          })
        }
      })
    })

    // 观察导航和资源性能
    observer.observe({ entryTypes: ['navigation', 'resource', 'paint', 'largest-contentful-paint'] })

    // 监控长任务
    if ('PerformanceLongTaskTiming' in window) {
      const longTaskObserver = new PerformanceObserver((list) => {
        list.getEntries().forEach((entry) => {
          console.warn('检测到长任务:', entry)
        })
      })
      longTaskObserver.observe({ entryTypes: ['longtask'] })
    }

    console.log('性能监控已初始化')
  } else {
    console.warn('当前浏览器不支持Performance API')
  }
}

/**
 * 获取页面加载性能数据
 */
export function getPageLoadMetrics(): {
  navigationStart: number
  domContentLoaded: number
  loadComplete: number
  firstContentfulPaint: number
} | null {
  if ('performance' in window) {
    const navigation = performance.getEntriesByType('navigation')[0] as PerformanceNavigationTiming
    const paintEntries = performance.getEntriesByType('paint')
    
    if (navigation) {
      return {
        navigationStart: navigation.navigationStart,
        domContentLoaded: navigation.domContentLoadedEventEnd - navigation.navigationStart,
        loadComplete: navigation.loadEventEnd - navigation.navigationStart,
        firstContentfulPaint: paintEntries.find(entry => entry.name === 'first-contentful-paint')?.startTime || 0
      }
    }
  }
  return null
}

/**
 * 监控内存使用情况
 */
export function monitorMemoryUsage(): void {
  if ('memory' in (performance as any)) {
    const memory = (performance as any).memory
    console.log('内存使用情况:', {
      used: memory.usedJSHeapSize,
      total: memory.totalJSHeapSize,
      limit: memory.jsHeapSizeLimit
    })
  }
}

/**
 * 记录自定义性能指标
 */
export function recordCustomMetric(name: string, duration: number, metadata?: Record<string, any>): void {
  if ('performance' in window) {
    performance.mark(`${name}-start`)
    performance.mark(`${name}-end`)
    performance.measure(name, `${name}-start`, `${name}-end`)
    
    // 记录自定义数据
    console.log(`自定义指标 ${name}: ${duration}ms`, metadata)
  }
}