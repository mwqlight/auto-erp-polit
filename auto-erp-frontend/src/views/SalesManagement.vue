<template>
  <div class="sales-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1 class="page-title">销售管理</h1>
      <div class="page-actions">
        <el-button type="primary" @click="addOrder">
          <el-icon><Plus /></el-icon>
          新增订单
        </el-button>
        <el-button @click="exportData">
          <el-icon><Download /></el-icon>
          导出数据
        </el-button>
      </div>
    </div>

    <!-- 销售概览 -->
    <div class="overview-section">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card total">
            <div class="stat-icon">
              <el-icon><SoldOut /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ formatAmount(stats.totalSales) }}</div>
              <div class="stat-label">总销售额</div>
              <div class="stat-trend" :class="{ up: stats.salesTrend > 0, down: stats.salesTrend < 0 }">
                <el-icon v-if="stats.salesTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.salesTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.salesTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card orders">
            <div class="stat-icon">
              <el-icon><Document /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.totalOrders }}</div>
              <div class="stat-label">总订单数</div>
              <div class="stat-trend" :class="{ up: stats.ordersTrend > 0, down: stats.ordersTrend < 0 }">
                <el-icon v-if="stats.ordersTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.ordersTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.ordersTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card customers">
            <div class="stat-icon">
              <el-icon><User /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.totalCustomers }}</div>
              <div class="stat-label">客户数量</div>
              <div class="stat-trend" :class="{ up: stats.customersTrend > 0, down: stats.customersTrend < 0 }">
                <el-icon v-if="stats.customersTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.customersTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.customersTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card conversion">
            <div class="stat-icon">
              <el-icon><TrendCharts /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.conversionRate }}%</div>
              <div class="stat-label">转化率</div>
              <div class="stat-trend" :class="{ up: stats.conversionTrend > 0, down: stats.conversionTrend < 0 }">
                <el-icon v-if="stats.conversionTrend > 0"><Top /></el-icon>
                <el-icon v-else-if="stats.conversionTrend < 0"><Bottom /></el-icon>
                {{ Math.abs(stats.conversionTrend) }}%
              </div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 图表区域 -->
    <div class="charts-section">
      <el-row :gutter="20">
        <!-- 销售趋势 -->
        <el-col :xs="24" :lg="12">
          <el-card class="chart-card">
            <template #header>
              <div class="card-header">
                <span>销售趋势分析</span>
                <el-select v-model="trendPeriod" size="small" style="width: 120px">
                  <el-option label="近7天" value="7d" />
                  <el-option label="近30天" value="30d" />
                  <el-option label="近90天" value="90d" />
                </el-select>
              </div>
            </template>
            <div class="chart-container">
              <div class="chart-placeholder">销售趋势图表区域</div>
            </div>
          </el-card>
        </el-col>

        <!-- 产品销量排行 -->
        <el-col :xs="24" :lg="12">
          <el-card class="chart-card">
            <template #header>
              <div class="card-header">
                <span>产品销量排行</span>
                <el-button text>查看详情</el-button>
              </div>
            </template>
            <div class="chart-container">
              <div class="chart-placeholder">产品销量排行图表区域</div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>

    <!-- 订单列表 -->
    <el-card class="orders-section">
      <template #header>
        <div class="card-header">
          <span>订单管理</span>
          <div class="filter-actions">
            <el-select v-model="orderStatus" size="small" placeholder="订单状态" style="width: 120px">
              <el-option label="全部" value="" />
              <el-option label="待付款" value="pending" />
              <el-option label="已付款" value="paid" />
              <el-option label="已发货" value="shipped" />
              <el-option label="已完成" value="completed" />
              <el-option label="已取消" value="cancelled" />
            </el-select>
            <el-date-picker
              v-model="orderDate"
              type="daterange"
              range-separator="至"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              size="small"
              style="width: 240px; margin-left: 8px"
            />
          </div>
        </div>
      </template>
      
      <el-table :data="orderData" v-loading="loading" stripe>
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="orderNo" label="订单号" width="140" />
        <el-table-column prop="customerName" label="客户名称" min-width="120" />
        <el-table-column prop="productName" label="产品名称" min-width="150" />
        <el-table-column prop="quantity" label="数量" width="80" align="right" />
        <el-table-column prop="amount" label="金额" width="120" align="right">
          <template #default="{ row }">
            ¥{{ formatAmount(row.amount) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" effect="light">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="160">
          <template #default="{ row }">
            {{ formatTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="viewOrder(row)">查看</el-button>
            <el-button size="small" type="primary" @click="editOrder(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="cancelOrder(row)" v-if="row.status === 'pending'">取消</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>

    <!-- 客户管理 -->
    <div class="customers-section">
      <el-card>
        <template #header>
          <div class="card-header">
            <span>客户管理</span>
            <el-button type="primary" size="small" @click="addCustomer">
              <el-icon><Plus /></el-icon>
              新增客户
            </el-button>
          </div>
        </template>
        <el-table :data="customerData" stripe>
          <el-table-column type="index" label="序号" width="60" />
          <el-table-column prop="name" label="客户名称" min-width="120" />
          <el-table-column prop="contact" label="联系人" width="100" />
          <el-table-column prop="phone" label="联系电话" width="120" />
          <el-table-column prop="totalOrders" label="订单数" width="80" align="right" />
          <el-table-column prop="totalAmount" label="总消费" width="120" align="right">
            <template #default="{ row }">
              ¥{{ formatAmount(row.totalAmount) }}
            </template>
          </el-table-column>
          <el-table-column prop="level" label="客户等级" width="100">
            <template #default="{ row }">
              <el-tag :type="getLevelType(row.level)">{{ row.level }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="120" fixed="right">
            <template #default="{ row }">
              <el-button size="small" @click="viewCustomer(row)">详情</el-button>
            </template>
          </el-table-column>
        </el-table>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'

// 响应式数据
const stats = reactive({
  totalSales: 1250000,
  totalOrders: 156,
  totalCustomers: 89,
  conversionRate: 23.5,
  salesTrend: 15.2,
  ordersTrend: 8.7,
  customersTrend: 5.3,
  conversionTrend: 2.1
})

const trendPeriod = ref('30d')
const orderStatus = ref('')
const orderDate = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const loading = ref(false)

const orderData = ref([
  {
    id: 1,
    orderNo: 'SO20231201001',
    customerName: '客户A',
    productName: '产品A',
    quantity: 10,
    amount: 5000,
    status: 'completed',
    createTime: new Date().getTime() - 86400000
  },
  {
    id: 2,
    orderNo: 'SO20231201002',
    customerName: '客户B',
    productName: '产品B',
    quantity: 5,
    amount: 3000,
    status: 'shipped',
    createTime: new Date().getTime() - 172800000
  },
  {
    id: 3,
    orderNo: 'SO20231201003',
    customerName: '客户C',
    productName: '产品C',
    quantity: 20,
    amount: 8000,
    status: 'paid',
    createTime: new Date().getTime() - 259200000
  },
  {
    id: 4,
    orderNo: 'SO20231201004',
    customerName: '客户D',
    productName: '产品A',
    quantity: 8,
    amount: 4000,
    status: 'pending',
    createTime: new Date().getTime() - 345600000
  }
])

const customerData = ref([
  {
    id: 1,
    name: '客户A',
    contact: '张三',
    phone: '13800138001',
    totalOrders: 15,
    totalAmount: 75000,
    level: 'VIP'
  },
  {
    id: 2,
    name: '客户B',
    contact: '李四',
    phone: '13800138002',
    totalOrders: 8,
    totalAmount: 42000,
    level: '重要'
  },
  {
    id: 3,
    name: '客户C',
    contact: '王五',
    phone: '13800138003',
    totalOrders: 3,
    totalAmount: 12000,
    level: '普通'
  }
])

// 方法
const addOrder = () => {
  ElMessage.info('新增订单功能开发中...')
}

const exportData = () => {
  ElMessage.info('导出功能开发中...')
}

const viewOrder = (row: any) => {
  ElMessage.info(`查看订单: ${row.orderNo}`)
}

const editOrder = (row: any) => {
  ElMessage.info(`编辑订单: ${row.orderNo}`)
}

const cancelOrder = async (row: any) => {
  try {
    await ElMessageBox.confirm(`确定取消订单"${row.orderNo}"吗？`, '提示', {
      type: 'warning'
    })
    
    ElMessage.success('订单取消成功')
    // 这里应该调用API取消订单
  } catch {
    // 用户取消操作
  }
}

const addCustomer = () => {
  ElMessage.info('新增客户功能开发中...')
}

const viewCustomer = (row: any) => {
  ElMessage.info(`查看客户: ${row.name}`)
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchData()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchData()
}

const fetchData = async () => {
  try {
    loading.value = true
    // 模拟API调用
    await new Promise(resolve => setTimeout(resolve, 1000))
    total.value = orderData.value.length
  } catch (error) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const formatAmount = (amount: number) => {
  return amount.toLocaleString('zh-CN')
}

const formatTime = (timestamp: number) => {
  return new Date(timestamp).toLocaleString('zh-CN')
}

const getStatusType = (status: string) => {
  const types: Record<string, string> = {
    pending: 'warning',
    paid: 'primary',
    shipped: 'info',
    completed: 'success',
    cancelled: 'danger'
  }
  return types[status] || 'info'
}

const getStatusText = (status: string) => {
  const texts: Record<string, string> = {
    pending: '待付款',
    paid: '已付款',
    shipped: '已发货',
    completed: '已完成',
    cancelled: '已取消'
  }
  return texts[status] || status
}

const getLevelType = (level: string) => {
  const types: Record<string, string> = {
    VIP: 'danger',
    重要: 'warning',
    普通: 'info'
  }
  return types[level] || 'info'
}

// 生命周期
onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.sales-container {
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

.stat-card.total {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-card.orders {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-card.customers {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-card.conversion {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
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

.orders-section {
  margin-bottom: 24px;
}

.filter-actions {
  display: flex;
  align-items: center;
  gap: 8px;
}

.pagination-container {
  margin-top: 16px;
  text-align: right;
}

.customers-section {
  margin-bottom: 24px;
}

@media (max-width: 768px) {
  .sales-container {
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
  
  .filter-actions {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
}
</style>