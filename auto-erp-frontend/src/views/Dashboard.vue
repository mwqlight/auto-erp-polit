<template>
  <div class="dashboard-container">
    <!-- 页面头部 -->
    <div class="dashboard-header">
      <h1 class="dashboard-title">企业智能驾驶舱</h1>
      <div class="dashboard-actions">
        <el-button type="primary" @click="refreshData">
          <el-icon><Refresh /></el-icon>
          刷新数据
        </el-button>
        <el-button @click="exportReport">
          <el-icon><Download /></el-icon>
          导出报告
        </el-button>
      </div>
    </div>

    <!-- 健康度概览 -->
    <div class="health-overview">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="health-card overall">
            <div class="health-icon">
              <el-icon><TrendCharts /></el-icon>
            </div>
            <div class="health-content">
              <div class="health-value">{{ overallHealth.score || 0 }}</div>
              <div class="health-label">整体健康度</div>
              <div class="health-status" :class="overallHealth.status">
                {{ getStatusText(overallHealth.status) }}
              </div>
            </div>
          </div>
        </el-col>
        
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="health-card financial">
            <div class="health-icon">
              <el-icon><Money /></el-icon>
            </div>
            <div class="health-content">
              <div class="health-value">{{ domainHealth.financial?.score || 0 }}</div>
              <div class="health-label">财务健康度</div>
              <div class="health-status" :class="domainHealth.financial?.status">
                {{ getStatusText(domainHealth.financial?.status) }}
              </div>
            </div>
          </div>
        </el-col>
        
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="health-card operational">
            <div class="health-icon">
              <el-icon><Operation /></el-icon>
            </div>
            <div class="health-content">
              <div class="health-value">{{ domainHealth.operational?.score || 0 }}</div>
              <div class="health-label">运营健康度</div>
              <div class="health-status" :class="domainHealth.operational?.status">
                {{ getStatusText(domainHealth.operational?.status) }}
              </div>
            </div>
          </div>
        </el-col>
        
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="health-card sales">
            <div class="health-icon">
              <el-icon><SoldOut /></el-icon>
            </div>
            <div class="health-content">
              <div class="health-value">{{ domainHealth.sales?.score || 0 }}</div>
              <div class="health-label">销售健康度</div>
              <div class="health-status" :class="domainHealth.sales?.status">
                {{ getStatusText(domainHealth.sales?.status) }}
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 3D数据可视化 -->
    <div class="visualization-section">
      <el-card>
        <template #header>
          <div class="card-header">
            <span>3D企业数据可视化</span>
            <el-button type="primary" text @click="toggle3DVisualization">
              {{ show3DVisualization ? '隐藏' : '显示' }} 3D视图
            </el-button>
          </div>
        </template>
        <div v-if="show3DVisualization" class="three-d-container">
          <ThreeDVisualization />
        </div>
        <div v-else class="visualization-placeholder">
          <el-empty description="点击显示3D数据可视化" />
        </div>
      </el-card>
    </div>

    <!-- 主要指标图表区域 -->
    <div class="metrics-section">
      <el-row :gutter="20">
        <!-- 健康度趋势图 -->
        <el-col :xs="24" :lg="12">
          <el-card class="chart-card">
            <template #header>
              <div class="card-header">
                <span>健康度趋势</span>
                <el-button text>查看详情</el-button>
              </div>
            </template>
            <div class="chart-container">
              <div class="chart-placeholder">健康度趋势图表区域</div>
            </div>
          </el-card>
        </el-col>

        <!-- 预警信息 -->
        <el-col :xs="24" :lg="12">
          <el-card class="alert-card">
            <template #header>
              <div class="card-header">
                <span>预警信息</span>
                <el-tag type="danger" v-if="alerts.length > 0">{{ alerts.length }}</el-tag>
              </div>
            </template>
            <div class="alert-list">
              <div v-if="alerts.length === 0" class="no-alerts">暂无预警信息</div>
              <div v-else class="alert-items">
                <div v-for="alert in alerts.slice(0, 5)" :key="alert.id" class="alert-item">
                  <div class="alert-icon" :class="alert.level">
                    <el-icon v-if="alert.level === 'critical'"><WarningFilled /></el-icon>
                    <el-icon v-else-if="alert.level === 'warning'"><Warning /></el-icon>
                    <el-icon v-else><InfoFilled /></el-icon>
                  </div>
                  <div class="alert-content">
                    <div class="alert-title">{{ alert.title }}</div>
                    <div class="alert-desc">{{ alert.description }}</div>
                    <div class="alert-time">{{ formatTime(alert.timestamp) }}</div>
                  </div>
                </div>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- AI洞察和建议 -->
    <div class="ai-insights-section">
      <el-card>
        <template #header>
          <div class="card-header">
            <span>AI洞察与建议</span>
            <el-button type="primary" text @click="getAIInsights">
              <el-icon><Magic /></el-icon>
              获取洞察
            </el-button>
          </div>
        </template>
        <div class="insights-content">
          <div v-if="insights.length === 0" class="no-insights">
            <el-empty description="暂无AI洞察" />
          </div>
          <div v-else class="insights-list">
            <div v-for="insight in insights" :key="insight.id" class="insight-item">
              <div class="insight-type" :class="insight.type">{{ insight.type }}</div>
              <div class="insight-content">{{ insight.content }}</div>
              <div class="insight-actions">
                <el-button size="small" text>查看详情</el-button>
                <el-button size="small" text>应用建议</el-button>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading || chartLoading" class="loading-overlay">
      <el-loading text="正在加载数据..." />
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, computed } from 'vue'
import { useEnterpriseHealth } from '@/composables/useEnterpriseHealth'
import { useInventoryOptimization } from '@/composables/useInventoryOptimization'
import { dashboardApi } from '@/api/modules/dashboard'
import { aiApi, type AIDecisionResponse } from '@/api/modules/ai'
import ThreeDVisualization from '@/components/visualization/ThreeDVisualization.vue'
import { ElMessage } from 'element-plus'
import type { Alert, Insight } from '@/types/enterprise'

// 使用组合式API
const { healthData, loading, error, fetchHealthData } = useEnterpriseHealth()
const { optimizationData } = useInventoryOptimization()

// 响应式数据
const alerts = ref<Alert[]>([])
const insights = ref<Insight[]>([])
const dashboardData = ref<any>({})
const chartLoading = ref(false)
const show3DVisualization = ref(false)

// 计算属性
const overallHealth = computed(() => healthData.value?.overall || { score: 0, status: 'unknown' })
const domainHealth = computed(() => healthData.value?.domains || {})

// 方法
const refreshData = async () => {
  try {
    chartLoading.value = true
    await Promise.all([
      fetchHealthData(),
      fetchDashboardData()
    ])
    ElMessage.success('数据刷新成功')
  } catch (err) {
    ElMessage.error('数据刷新失败')
  } finally {
    chartLoading.value = false
  }
}

const exportReport = () => {
  ElMessage.info('导出功能开发中...')
}

const fetchDashboardData = async () => {
  try {
    const response = await dashboardApi.getDashboardOverview()
    if (response.data.code === 200) {
      dashboardData.value = response.data.data
    }
  } catch (err) {
    console.error('获取仪表盘数据失败:', err)
  }
}

const getAIInsights = async () => {
  try {
    const response = await aiApi.getComprehensiveAdvice()
    if (response.data.code === 200) {
      const aiDecisions = response.data.data
      
      // 转换AI决策为洞察格式
      insights.value = aiDecisions.map((decision: AIDecisionResponse, index: number) => ({
        id: index + 1,
        type: getInsightType(decision.impactLevel),
        content: generateInsightContent(decision),
        timestamp: new Date().getTime(),
        confidence: decision.confidence,
        implementationTime: decision.implementationTime
      }))
      
      ElMessage.success('AI洞察获取成功')
    }
  } catch (err) {
    console.error('获取AI洞察失败:', err)
    ElMessage.error('获取AI洞察失败，使用模拟数据')
    
    // 如果API调用失败，使用模拟数据
    insights.value = [
      {
        id: 1,
        type: '优化建议',
        content: '建议优化库存管理策略，减少库存积压风险',
        timestamp: new Date().getTime(),
        confidence: 0.85,
        implementationTime: '2-4周'
      },
      {
        id: 2,
        type: '风险预警',
        content: '财务健康度较低，建议关注现金流管理',
        timestamp: new Date().getTime(),
        confidence: 0.78,
        implementationTime: '1-3个月'
      }
    ]
  }
}

const getInsightType = (impactLevel: string): string => {
  switch (impactLevel) {
    case '高': return '风险预警'
    case '中等': return '优化建议'
    case '低': return '运营良好'
    default: return '优化建议'
  }
}

const generateInsightContent = (decision: AIDecisionResponse): string => {
  if (decision.recommendations && decision.recommendations.length > 0) {
    return `${decision.type}: ${decision.recommendations[0]}`
  }
  return `${decision.type}: 暂无具体建议`
}

const toggle3DVisualization = () => {
  show3DVisualization.value = !show3DVisualization.value
  if (show3DVisualization.value) {
    ElMessage.success('3D可视化已开启')
  }
}

const getStatusText = (status?: string) => {
  switch (status) {
    case 'excellent': return '优秀'
    case 'good': return '良好'
    case 'fair': return '一般'
    case 'poor': return '较差'
    default: return '未知'
  }
}

const formatTime = (timestamp: number) => {
  return new Date(timestamp).toLocaleString('zh-CN')
}

// 生命周期
onMounted(async () => {
  try {
    chartLoading.value = true
    await Promise.all([
      fetchHealthData(),
      fetchDashboardData(),
      fetchInventoryAlerts()
    ])
  } catch (err) {
    console.error('初始化数据失败:', err)
  } finally {
    chartLoading.value = false
  }
})

const fetchInventoryAlerts = async () => {
  try {
    const response = await dashboardApi.getInventoryAlerts()
    if (response.data.code === 200) {
      const alertData = response.data.data
      
      // 转换预警数据格式
      if (alertData && alertData.length > 0) {
        alerts.value = alertData.map((alert: any, index: number) => ({
          id: index + 1,
          title: alert.productName ? `${alert.productName}库存预警` : '库存预警',
          description: alert.message || '库存低于安全水平',
          level: alert.level || 'warning',
          timestamp: new Date().getTime()
        }))
      }
    }
  } catch (err) {
    console.error('获取库存预警失败:', err)
    // 如果API调用失败，使用默认预警数据
    alerts.value = [
      {
        id: 1,
        title: '库存预警',
        description: '产品A库存低于安全水平',
        level: 'warning',
        timestamp: new Date().getTime() - 3600000
      },
      {
        id: 2,
        title: '财务预警',
        description: '本月现金流紧张',
        level: 'critical',
        timestamp: new Date().getTime() - 7200000
      }
    ]
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 20px;
  min-height: calc(100vh - 120px);
}

.dashboard-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.dashboard-title {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.health-overview {
  margin-bottom: 24px;
}

.health-card {
  display: flex;
  align-items: center;
  padding: 20px;
  border-radius: 8px;
  color: white;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.health-card.overall {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.health-card.financial {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.health-card.operational {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.health-card.sales {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.health-icon {
  font-size: 32px;
  margin-right: 16px;
  opacity: 0.8;
}

.health-content {
  flex: 1;
}

.health-value {
  font-size: 32px;
  font-weight: 700;
  margin-bottom: 4px;
}

.health-label {
  font-size: 14px;
  opacity: 0.9;
  margin-bottom: 4px;
}

.health-status {
  font-size: 12px;
  padding: 2px 8px;
  border-radius: 12px;
  background: rgba(255, 255, 255, 0.2);
  display: inline-block;
}

.health-status.excellent {
  background: rgba(34, 197, 94, 0.2);
}

.health-status.good {
  background: rgba(59, 130, 246, 0.2);
}

.health-status.fair {
  background: rgba(245, 158, 11, 0.2);
}

.health-status.poor {
  background: rgba(239, 68, 68, 0.2);
}

.visualization-section {
  margin-bottom: 24px;
}

.three-d-container {
  height: 500px;
  border-radius: 4px;
  overflow: hidden;
}

.visualization-placeholder {
  height: 200px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.metrics-section {
  margin-bottom: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.chart-container {
  height: 300px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f8f9fa;
  border-radius: 4px;
}

.chart-placeholder {
  color: #909399;
  font-size: 14px;
}

.alert-list {
  max-height: 300px;
  overflow-y: auto;
}

.no-alerts {
  text-align: center;
  color: #909399;
  padding: 40px 0;
}

.alert-item {
  display: flex;
  align-items: flex-start;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.alert-item:last-child {
  border-bottom: none;
}

.alert-icon {
  margin-right: 12px;
  font-size: 18px;
  margin-top: 2px;
}

.alert-icon.critical {
  color: #f56c6c;
}

.alert-icon.warning {
  color: #e6a23c;
}

.alert-icon.info {
  color: #909399;
}

.alert-content {
  flex: 1;
}

.alert-title {
  font-weight: 600;
  margin-bottom: 4px;
}

.alert-desc {
  font-size: 12px;
  color: #606266;
  margin-bottom: 4px;
}

.alert-time {
  font-size: 12px;
  color: #909399;
}

.ai-insights-section {
  margin-bottom: 24px;
}

.insights-content {
  min-height: 200px;
}

.no-insights {
  padding: 40px 0;
}

.insight-item {
  padding: 16px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  margin-bottom: 12px;
}

.insight-item:last-child {
  margin-bottom: 0;
}

.insight-type {
  display: inline-block;
  padding: 2px 8px;
  border-radius: 12px;
  font-size: 12px;
  color: white;
  margin-bottom: 8px;
}

.insight-type.优化建议 {
  background: #67c23a;
}

.insight-type.风险预警 {
  background: #e6a23c;
}

.insight-content {
  margin-bottom: 8px;
  line-height: 1.5;
}

.insight-actions {
  text-align: right;
}

.loading-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(255, 255, 255, 0.8);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
}

@media (max-width: 768px) {
  .dashboard-container {
    padding: 16px;
  }
  
  .dashboard-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .health-value {
    font-size: 24px;
  }
}
</style>