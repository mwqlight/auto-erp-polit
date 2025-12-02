<template>
  <div class="financial-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1 class="page-title">财务管理</h1>
      <div class="page-actions">
        <el-button type="primary" @click="generateReport">
          <el-icon><Document /></el-icon>
          生成报表
        </el-button>
        <el-button @click="exportData">
          <el-icon><Download /></el-icon>
          导出数据
        </el-button>
      </div>
    </div>

    <!-- 财务概览 -->
    <div class="overview-section">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card income">
            <div class="stat-icon">
              <el-icon><TrendCharts /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">¥{{ formatAmount(stats.totalIncome) }}</div>
              <div class="stat-label">总收入</div>
              <div class="stat-trend" :class="{ up: stats.incomeTrend > 0, down: stats.incomeTrend < 0 }">
                <el-icon v-if="stats.incomeTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.incomeTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.incomeTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card expense">
            <div class="stat-icon">
              <el-icon><Money /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">¥{{ formatAmount(stats.totalExpense) }}</div>
              <div class="stat-label">总支出</div>
              <div class="stat-trend" :class="{ up: stats.expenseTrend < 0, down: stats.expenseTrend > 0 }">
                <el-icon v-if="stats.expenseTrend < 0"><Top /></el-icon>
                <el-icon v-else-if="stats.expenseTrend > 0"><Bottom /></el-icon>
                {{ Math.abs(stats.expenseTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card profit">
            <div class="stat-icon">
              <el-icon><Coin /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">¥{{ formatAmount(stats.netProfit) }}</div>
              <div class="stat-label">净利润</div>
              <div class="stat-trend" :class="{ up: stats.profitTrend > 0, down: stats.profitTrend < 0 }">
                <el-icon v-if="stats.profitTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.profitTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.profitTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card cashflow">
            <div class="stat-icon">
              <el-icon><CreditCard /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">¥{{ formatAmount(stats.cashFlow) }}</div>
              <div class="stat-label">现金流</div>
              <div class="stat-trend" :class="{ up: stats.cashflowTrend > 0, down: stats.cashflowTrend < 0 }">
                <el-icon v-if="stats.cashflowTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.cashflowTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.cashflowTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 图表区域 -->
    <div class="charts-section">
      <el-row :gutter="20">
        <!-- 收入支出趋势 -->
        <el-col :xs="24" :lg="12">
          <el-card class="chart-card">
            <template #header>
              <div class="card-header">
                <span>收入支出趋势</span>
                <el-select v-model="trendPeriod" size="small" style="width: 120px">
                  <el-option label="近7天" value="7d" />
                  <el-option label="近30天" value="30d" />
                  <el-option label="近90天" value="90d" />
                </el-select>
              </div>
            </template>
            <div class="chart-container">
              <div class="chart-placeholder">收入支出趋势图表区域</div>
            </div>
          </el-card>
        </el-col>

        <!-- 费用构成 -->
        <el-col :xs="24" :lg="12">
          <el-card class="chart-card">
            <template #header>
              <div class="card-header">
                <span>费用构成分析</span>
                <el-button text>查看详情</el-button>
              </div>
            </template>
            <div class="chart-container">
              <div class="chart-placeholder">费用构成饼图区域</div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 财务报表 -->
    <el-card class="reports-section">
      <template #header>
        <div class="card-header">
          <span>财务报表</span>
          <div class="report-actions">
            <el-select v-model="reportType" size="small" style="width: 120px">
              <el-option label="利润表" value="income" />
              <el-option label="资产负债表" value="balance" />
              <el-option label="现金流量表" value="cashflow" />
            </el-select>
            <el-date-picker
              v-model="reportDate"
              type="month"
              placeholder="选择月份"
              size="small"
              style="width: 140px; margin-left: 8px"
            />
          </div>
        </div>
      </template>
      
      <el-table :data="reportData" v-loading="loading" stripe>
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="item" label="项目" min-width="200" />
        <el-table-column prop="amount" label="金额" width="150" align="right">
          <template #default="{ row }">
            ¥{{ formatAmount(row.amount) }}
          </template>
        </el-table-column>
        <el-table-column prop="percentage" label="占比" width="100" align="right">
          <template #default="{ row }">
            {{ row.percentage }}%
          </template>
        </el-table-column>
        <el-table-column prop="trend" label="趋势" width="100" align="center">
          <template #default="{ row }">
            <el-tag 
              :type="row.trend > 0 ? 'success' : row.trend < 0 ? 'danger' : 'info'"
              size="small"
            >
              <el-icon v-if="row.trend > 0"><Top /></el-icon>
              <el-icon v-else-if="row.trend < 0"><Bottom /></el-icon>
              {{ Math.abs(row.trend) }}%
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="viewDetail(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 财务预警 -->
    <div class="alerts-section">
      <el-card>
        <template #header>
          <div class="card-header">
            <span>财务预警</span>
            <el-tag type="danger" v-if="alerts.length > 0">{{ alerts.length }}</el-tag>
          </div>
        </template>
        <div class="alerts-list">
          <div v-if="alerts.length === 0" class="no-alerts">
            <el-empty description="暂无财务预警" />
          </div>
          <div v-else class="alert-items">
            <div v-for="alert in alerts" :key="alert.id" class="alert-item">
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
              <div class="alert-actions">
                <el-button size="small" text>处理</el-button>
              </div>
            </div>
          </div>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'

// 响应式数据
const stats = reactive({
  totalIncome: 1250000,
  totalExpense: 890000,
  netProfit: 360000,
  cashFlow: 280000,
  incomeTrend: 15.2,
  expenseTrend: 8.7,
  profitTrend: 22.5,
  cashflowTrend: 12.3
})

const trendPeriod = ref('30d')
const reportType = ref('income')
const reportDate = ref(new Date())
const loading = ref(false)
const alerts = ref<any[]>([])

const reportData = ref([
  { id: 1, item: '主营业务收入', amount: 1000000, percentage: 80, trend: 12.5 },
  { id: 2, item: '其他业务收入', amount: 250000, percentage: 20, trend: 8.3 },
  { id: 3, item: '营业成本', amount: 600000, percentage: 48, trend: 6.7 },
  { id: 4, item: '销售费用', amount: 150000, percentage: 12, trend: 15.2 },
  { id: 5, item: '管理费用', amount: 80000, percentage: 6.4, trend: 4.3 },
  { id: 6, item: '财务费用', amount: 60000, percentage: 4.8, trend: -2.1 }
])

// 方法
const generateReport = () => {
  ElMessage.success('财务报表生成成功')
}

const exportData = () => {
  ElMessage.info('导出功能开发中...')
}

const viewDetail = (row: any) => {
  ElMessage.info(`查看详情: ${row.item}`)
}

const formatAmount = (amount: number) => {
  return amount.toLocaleString('zh-CN')
}

const formatTime = (timestamp: number) => {
  return new Date(timestamp).toLocaleString('zh-CN')
}

// 生命周期
onMounted(() => {
  // 模拟预警数据
  alerts.value = [
    {
      id: 1,
      title: '现金流预警',
      description: '本月现金流较上月下降15%，建议关注',
      level: 'warning',
      timestamp: new Date().getTime() - 3600000
    },
    {
      id: 2,
      title: '费用超支',
      description: '销售费用超出预算20%',
      level: 'critical',
      timestamp: new Date().getTime() - 7200000
    }
  ]
})
</script>

<style scoped>
.financial-container {
  padding: 20px;
  min-height: calc(100vh - 120px);
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-title {
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.overview-section {
  margin-bottom: 24px;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
  border-radius: 8px;
  color: white;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.stat-card.income {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-card.expense {
  background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
}

.stat-card.profit {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-card.cashflow {
  background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
}

.stat-icon {
  font-size: 32px;
  margin-right: 16px;
  opacity: 0.8;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: 700;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
  margin-bottom: 4px;
}

.stat-trend {
  font-size: 12px;
  display: flex;
  align-items: center;
  gap: 4px;
}

.stat-trend.up {
  color: rgba(34, 197, 94, 0.9);
}

.stat-trend.down {
  color: rgba(239, 68, 68, 0.9);
}

.charts-section {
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

.reports-section {
  margin-bottom: 24px;
}

.report-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.alerts-list {
  max-height: 300px;
  overflow-y: auto;
}

.no-alerts {
  padding: 40px 0;
}

.alert-item {
  display: flex;
  align-items: center;
  padding: 12px 0;
  border-bottom: 1px solid #f0f0f0;
}

.alert-item:last-child {
  border-bottom: none;
}

.alert-icon {
  margin-right: 12px;
  font-size: 18px;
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

.alert-actions {
  margin-left: 12px;
}

@media (max-width: 768px) {
  .financial-container {
    padding: 16px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .stat-value {
    font-size: 20px;
  }
  
  .report-actions {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
}
</style>