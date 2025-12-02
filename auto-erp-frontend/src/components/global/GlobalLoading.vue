<template>
  <div v-if="isLoading" class="global-loading">
    <!-- 加载遮罩 -->
    <div class="loading-mask"></div>
    
    <!-- 加载内容 -->
    <div class="loading-content">
      <!-- 加载动画 -->
      <div class="loading-animation">
        <div class="spinner">
          <div class="spinner-ring"></div>
          <div class="spinner-ring"></div>
          <div class="spinner-ring"></div>
          <div class="spinner-ring"></div>
        </div>
        
        <!-- 加载文本 -->
        <div class="loading-text">
          <div class="loading-title">{{ loadingTitle }}</div>
          <div class="loading-subtitle" v-if="loadingSubtitle">{{ loadingSubtitle }}</div>
          <div class="loading-progress" v-if="showProgress">
            <div class="progress-bar">
              <div 
                class="progress-fill" 
                :style="{ width: progress + '%' }"
              ></div>
            </div>
            <span class="progress-text">{{ progress }}%</span>
          </div>
        </div>
      </div>
      
      <!-- 加载提示 -->
      <div class="loading-tips" v-if="loadingTips.length > 0">
        <div class="tip-item">{{ currentTip }}</div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from 'vue'

// 响应式数据
const isLoading = ref(false)
const loadingTitle = ref('加载中...')
const loadingSubtitle = ref('')
const showProgress = ref(false)
const progress = ref(0)
const loadingTips = ref<string[]>([])
const currentTipIndex = ref(0)

// 计算属性
const currentTip = computed(() => {
  return loadingTips.value[currentTipIndex.value] || ''
})

// 显示加载
const showLoading = (options: {
  title?: string
  subtitle?: string
  showProgress?: boolean
  tips?: string[]
} = {}) => {
  isLoading.value = true
  loadingTitle.value = options.title || '加载中...'
  loadingSubtitle.value = options.subtitle || ''
  showProgress.value = options.showProgress || false
  loadingTips.value = options.tips || []
  progress.value = 0
  currentTipIndex.value = 0
  
  // 开始轮播提示
  if (loadingTips.value.length > 1) {
    startTipRotation()
  }
}

// 隐藏加载
const hideLoading = () => {
  isLoading.value = false
  stopTipRotation()
}

// 更新进度
const updateProgress = (value: number) => {
  progress.value = Math.min(100, Math.max(0, value))
}

// 更新标题
const updateTitle = (title: string) => {
  loadingTitle.value = title
}

// 更新副标题
const updateSubtitle = (subtitle: string) => {
  loadingSubtitle.value = subtitle
}

// 提示轮播
let tipInterval: number | null = null

const startTipRotation = () => {
  if (loadingTips.value.length <= 1) return
  
  tipInterval = window.setInterval(() => {
    currentTipIndex.value = (currentTipIndex.value + 1) % loadingTips.value.length
  }, 3000)
}

const stopTipRotation = () => {
  if (tipInterval) {
    clearInterval(tipInterval)
    tipInterval = null
  }
}

// 全局事件监听
const handleGlobalLoading = (event: CustomEvent) => {
  const { action, ...options } = event.detail
  
  switch (action) {
    case 'show':
      showLoading(options)
      break
    case 'hide':
      hideLoading()
      break
    case 'updateProgress':
      updateProgress(options.progress)
      break
    case 'updateTitle':
      updateTitle(options.title)
      break
    case 'updateSubtitle':
      updateSubtitle(options.subtitle)
      break
  }
}

// 生命周期
onMounted(() => {
  // 监听全局加载事件
  window.addEventListener('global-loading', handleGlobalLoading as EventListener)
  
  // 暴露方法到全局
  ;(window as any).$loading = {
    show: showLoading,
    hide: hideLoading,
    updateProgress,
    updateTitle,
    updateSubtitle
  }
})

onUnmounted(() => {
  window.removeEventListener('global-loading', handleGlobalLoading as EventListener)
  stopTipRotation()
})

// 导出方法供其他组件使用
defineExpose({
  showLoading,
  hideLoading,
  updateProgress,
  updateTitle,
  updateSubtitle
})
</script>

<style scoped lang="scss">
.global-loading {
  position: fixed;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  z-index: 9998;
  display: flex;
  align-items: center;
  justify-content: center;
}

.loading-mask {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(0, 0, 0, 0.5);
  backdrop-filter: blur(4px);
}

.loading-content {
  position: relative;
  z-index: 1;
  text-align: center;
  color: #fff;
}

.loading-animation {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 24px;
}

.spinner {
  position: relative;
  width: 80px;
  height: 80px;
}

.spinner-ring {
  position: absolute;
  width: 64px;
  height: 64px;
  margin: 8px;
  border: 8px solid transparent;
  border-radius: 50%;
  animation: spinner 1.2s cubic-bezier(0.5, 0, 0.5, 1) infinite;
  
  &:nth-child(1) {
    border-top-color: #409eff;
    animation-delay: -0.45s;
  }
  
  &:nth-child(2) {
    border-top-color: #67c23a;
    animation-delay: -0.3s;
  }
  
  &:nth-child(3) {
    border-top-color: #e6a23c;
    animation-delay: -0.15s;
  }
  
  &:nth-child(4) {
    border-top-color: #f56c6c;
    animation-delay: 0s;
  }
}

.loading-text {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.loading-title {
  font-size: 18px;
  font-weight: 600;
  color: #fff;
}

.loading-subtitle {
  font-size: 14px;
  color: rgba(255, 255, 255, 0.8);
}

.loading-progress {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-top: 8px;
}

.progress-bar {
  flex: 1;
  height: 6px;
  background: rgba(255, 255, 255, 0.2);
  border-radius: 3px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background: linear-gradient(90deg, #409eff, #67c23a);
  border-radius: 3px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 12px;
  color: rgba(255, 255, 255, 0.8);
  min-width: 40px;
}

.loading-tips {
  margin-top: 24px;
  padding: 12px 20px;
  background: rgba(255, 255, 255, 0.1);
  border-radius: 8px;
  backdrop-filter: blur(10px);
  
  .tip-item {
    font-size: 14px;
    color: rgba(255, 255, 255, 0.9);
    animation: fadeInOut 3s ease-in-out infinite;
  }
}

// 动画
@keyframes spinner {
  0% {
    transform: rotate(0deg);
  }
  100% {
    transform: rotate(360deg);
  }
}

@keyframes fadeInOut {
  0%, 100% {
    opacity: 0.5;
  }
  50% {
    opacity: 1;
  }
}

// 响应式设计
@media (max-width: 768px) {
  .spinner {
    width: 60px;
    height: 60px;
  }
  
  .spinner-ring {
    width: 48px;
    height: 48px;
    border-width: 6px;
  }
  
  .loading-title {
    font-size: 16px;
  }
  
  .loading-subtitle {
    font-size: 13px;
  }
  
  .loading-tips {
    margin-top: 16px;
    padding: 8px 16px;
    
    .tip-item {
      font-size: 13px;
    }
  }
}
</style>