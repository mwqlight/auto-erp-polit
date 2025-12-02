<template>
  <div class="three-d-visualization">
    <!-- 3D可视化容器 -->
    <div ref="container" class="three-container"></div>
    
    <!-- 控制面板 -->
    <div class="control-panel">
      <div class="control-group">
        <h4>视图控制</h4>
        <el-button-group>
          <el-button size="small" @click="switchView('overview')" :type="currentView === 'overview' ? 'primary' : ''">
            总览
          </el-button>
          <el-button size="small" @click="switchView('financial')" :type="currentView === 'financial' ? 'primary' : ''">
            财务
          </el-button>
          <el-button size="small" @click="switchView('inventory')" :type="currentView === 'inventory' ? 'primary' : ''">
            库存
          </el-button>
          <el-button size="small" @click="switchView('sales')" :type="currentView === 'sales' ? 'primary' : ''">
            销售
          </el-button>
        </el-button-group>
      </div>
      
      <div class="control-group">
        <h4>动画控制</h4>
        <el-button size="small" @click="toggleAnimation">
          {{ isAnimating ? '暂停' : '播放' }}
        </el-button>
        <el-button size="small" @click="resetCamera">重置视角</el-button>
      </div>
      
      <div class="control-group">
        <h4>数据筛选</h4>
        <el-select v-model="selectedPeriod" size="small" placeholder="选择周期">
          <el-option label="本月" value="month"></el-option>
          <el-option label="本季度" value="quarter"></el-option>
          <el-option label="本年度" value="year"></el-option>
        </el-select>
      </div>
    </div>
    
    <!-- 数据提示框 -->
    <div v-if="tooltipData" class="tooltip" :style="{ left: tooltipPosition.x + 'px', top: tooltipPosition.y + 'px' }">
      <div class="tooltip-content">
        <h5>{{ tooltipData.title }}</h5>
        <p>{{ tooltipData.description }}</p>
        <div class="tooltip-metrics">
          <div v-for="metric in tooltipData.metrics" :key="metric.label" class="metric-item">
            <span class="metric-label">{{ metric.label }}:</span>
            <span class="metric-value">{{ metric.value }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted, watch } from 'vue'
import * as THREE from 'three'
import { OrbitControls } from 'three/examples/jsm/controls/OrbitControls'

// 响应式数据
const container = ref<HTMLElement>()
const currentView = ref('overview')
const isAnimating = ref(true)
const selectedPeriod = ref('month')
const tooltipData = ref<any>(null)
const tooltipPosition = ref({ x: 0, y: 0 })

// Three.js相关变量
let scene: THREE.Scene
let camera: THREE.PerspectiveCamera
let renderer: THREE.WebGLRenderer
let controls: OrbitControls
let animationId: number

// 初始化3D场景
const initScene = () => {
  if (!container.value) return
  
  // 创建场景
  scene = new THREE.Scene()
  scene.background = new THREE.Color(0xf0f2f5)
  
  // 创建相机
  camera = new THREE.PerspectiveCamera(
    75,
    container.value.clientWidth / container.value.clientHeight,
    0.1,
    1000
  )
  camera.position.set(0, 5, 10)
  
  // 创建渲染器
  renderer = new THREE.WebGLRenderer({ antialias: true })
  renderer.setSize(container.value.clientWidth, container.value.clientHeight)
  renderer.setPixelRatio(window.devicePixelRatio)
  container.value.appendChild(renderer.domElement)
  
  // 添加控制器
  controls = new OrbitControls(camera, renderer.domElement)
  controls.enableDamping = true
  controls.dampingFactor = 0.05
  
  // 添加光源
  const ambientLight = new THREE.AmbientLight(0x404040, 0.6)
  scene.add(ambientLight)
  
  const directionalLight = new THREE.DirectionalLight(0xffffff, 0.8)
  directionalLight.position.set(10, 10, 5)
  scene.add(directionalLight)
  
  // 添加网格地面
  const gridHelper = new THREE.GridHelper(20, 20, 0x888888, 0x444444)
  scene.add(gridHelper)
  
  // 创建初始数据可视化
  createDataVisualization()
  
  // 开始动画循环
  animate()
}

// 创建数据可视化
const createDataVisualization = () => {
  // 清除现有对象
  scene.children.filter(child => child.type === 'Group').forEach(child => scene.remove(child))
  
  // 创建数据组
  const dataGroup = new THREE.Group()
  
  // 模拟企业数据 - 使用不同形状和颜色表示不同指标
  const metrics = [
    { type: 'sales', value: 85, color: 0xff6b6b, position: { x: -5, y: 2, z: 0 } },
    { type: 'inventory', value: 60, color: 0x4ecdc4, position: { x: 0, y: 2, z: 0 } },
    { type: 'financial', value: 75, color: 0x45b7d1, position: { x: 5, y: 2, z: 0 } },
    { type: 'employee', value: 90, color: 0x96ceb4, position: { x: -2.5, y: 0, z: 0 } },
    { type: 'product', value: 70, color: 0xfeca57, position: { x: 2.5, y: 0, z: 0 } }
  ]
  
  metrics.forEach(metric => {
    // 创建数据柱状体
    const geometry = new THREE.CylinderGeometry(0.5, 0.5, metric.value / 10, 32)
    const material = new THREE.MeshPhongMaterial({ color: metric.color })
    const cylinder = new THREE.Mesh(geometry, material)
    
    cylinder.position.set(metric.position.x, metric.value / 20, metric.position.z)
    cylinder.userData = { type: metric.type, value: metric.value }
    
    // 添加交互事件
    cylinder.userData.onClick = () => {
      showTooltip(metric, { x: event.clientX, y: event.clientY })
    }
    
    dataGroup.add(cylinder)
    
    // 添加标签
    const labelGeometry = new THREE.PlaneGeometry(2, 0.5)
    const labelMaterial = new THREE.MeshBasicMaterial({ 
      color: 0x000000,
      transparent: true,
      opacity: 0.8
    })
    const label = new THREE.Mesh(labelGeometry, labelMaterial)
    label.position.set(metric.position.x, metric.value / 10 + 1, metric.position.z)
    label.rotation.x = -Math.PI / 2
    
    // 添加文字（简化版，实际项目中可以使用CSS2DRenderer）
    dataGroup.add(label)
  })
  
  scene.add(dataGroup)
}

// 显示工具提示
const showTooltip = (data: any, position: { x: number, y: number }) => {
  tooltipData.value = {
    title: getMetricTitle(data.type),
    description: getMetricDescription(data.type),
    metrics: [
      { label: '当前值', value: data.value },
      { label: '健康度', value: getHealthStatus(data.value) }
    ]
  }
  tooltipPosition.value = position
  
  // 3秒后自动隐藏
  setTimeout(() => {
    tooltipData.value = null
  }, 3000)
}

// 获取指标标题
const getMetricTitle = (type: string) => {
  const titles: { [key: string]: string } = {
    sales: '销售指标',
    inventory: '库存指标',
    financial: '财务指标',
    employee: '员工指标',
    product: '产品指标'
  }
  return titles[type] || '未知指标'
}

// 获取指标描述
const getMetricDescription = (type: string) => {
  const descriptions: { [key: string]: string } = {
    sales: '销售业绩和增长趋势',
    inventory: '库存周转和优化情况',
    financial: '财务健康和盈利能力',
    employee: '员工绩效和满意度',
    product: '产品质量和市场表现'
  }
  return descriptions[type] || '暂无描述'
}

// 获取健康状态
const getHealthStatus = (value: number) => {
  if (value >= 80) return '优秀'
  if (value >= 60) return '良好'
  if (value >= 40) return '一般'
  return '较差'
}

// 动画循环
const animate = () => {
  if (!isAnimating.value) return
  
  animationId = requestAnimationFrame(animate)
  
  // 更新控制器
  controls.update()
  
  // 简单的旋转动画
  scene.children.forEach(child => {
    if (child.type === 'Group') {
      child.rotation.y += 0.005
    }
  })
  
  renderer.render(scene, camera)
}

// 切换视图
const switchView = (view: string) => {
  currentView.value = view
  
  // 根据视图调整相机位置
  switch (view) {
    case 'overview':
      camera.position.set(0, 5, 10)
      break
    case 'financial':
      camera.position.set(5, 3, 8)
      break
    case 'inventory':
      camera.position.set(0, 3, 8)
      break
    case 'sales':
      camera.position.set(-5, 3, 8)
      break
  }
  controls.update()
}

// 切换动画状态
const toggleAnimation = () => {
  isAnimating.value = !isAnimating.value
  if (isAnimating.value) {
    animate()
  }
}

// 重置相机
const resetCamera = () => {
  camera.position.set(0, 5, 10)
  controls.reset()
}

// 窗口大小变化处理
const handleResize = () => {
  if (!container.value) return
  
  camera.aspect = container.value.clientWidth / container.value.clientHeight
  camera.updateProjectionMatrix()
  renderer.setSize(container.value.clientWidth, container.value.clientHeight)
}

// 生命周期
onMounted(() => {
  initScene()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  if (animationId) {
    cancelAnimationFrame(animationId)
  }
  window.removeEventListener('resize', handleResize)
  
  if (renderer) {
    renderer.dispose()
  }
})

// 监听周期变化
watch(selectedPeriod, (newPeriod) => {
  // 重新创建可视化（实际项目中应该根据新周期获取数据）
  createDataVisualization()
})
</script>

<style scoped>
.three-d-visualization {
  position: relative;
  width: 100%;
  height: 600px;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  overflow: hidden;
}

.three-container {
  width: 100%;
  height: 100%;
}

.control-panel {
  position: absolute;
  top: 20px;
  right: 20px;
  background: rgba(255, 255, 255, 0.9);
  padding: 16px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  min-width: 200px;
}

.control-group {
  margin-bottom: 16px;
}

.control-group:last-child {
  margin-bottom: 0;
}

.control-group h4 {
  margin: 0 0 8px 0;
  font-size: 14px;
  color: #606266;
}

.tooltip {
  position: absolute;
  background: rgba(0, 0, 0, 0.8);
  color: white;
  padding: 12px;
  border-radius: 4px;
  font-size: 12px;
  max-width: 250px;
  z-index: 1000;
}

.tooltip-content h5 {
  margin: 0 0 8px 0;
  font-size: 14px;
}

.tooltip-content p {
  margin: 0 0 8px 0;
  opacity: 0.8;
}

.metric-item {
  display: flex;
  justify-content: space-between;
  margin-bottom: 4px;
}

.metric-item:last-child {
  margin-bottom: 0;
}

.metric-label {
  opacity: 0.8;
}

.metric-value {
  font-weight: 600;
}
</style>