<template>
  <div class="inventory-container">
    <!-- 页面头部 -->
    <div class="page-header">
      <h1 class="page-title">库存管理</h1>
      <div class="page-actions">
        <el-button type="primary" @click="runOptimization">
          <el-icon><Magic /></el-icon>
          AI库存优化
        </el-button>
        <el-button @click="exportData">
          <el-icon><Download /></el-icon>
          导出数据
        </el-button>
      </div>
    </div>

    <!-- 搜索和筛选区域 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="产品名称">
          <el-input v-model="searchForm.productName" placeholder="请输入产品名称" clearable />
        </el-form-item>
        <el-form-item label="产品分类">
          <el-select v-model="searchForm.category" placeholder="请选择分类" clearable>
            <el-option label="原材料" value="raw" />
            <el-option label="半成品" value="semi" />
            <el-option label="成品" value="finished" />
          </el-select>
        </el-form-item>
        <el-form-item label="库存状态">
          <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
            <el-option label="充足" value="sufficient" />
            <el-option label="预警" value="warning" />
            <el-option label="缺货" value="out" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">查询</el-button>
          <el-button @click="resetSearch">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 库存概览 -->
    <div class="overview-section">
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card total">
            <div class="stat-icon">
              <el-icon><Box /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.totalProducts }}</div>
              <div class="stat-label">总产品数</div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card value">
            <div class="stat-icon">
              <el-icon><Money /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">¥{{ formatAmount(stats.totalValue) }}</div>
              <div class="stat-label">库存总值</div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card warning">
            <div class="stat-icon">
              <el-icon><Warning /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.warningProducts }}</div>
              <div class="stat-label">预警产品</div>
            </div>
          </div>
        </el-col>
        <el-col :xs="24" :sm="12" :md="6" :lg="6">
          <div class="stat-card out">
            <div class="stat-icon">
              <el-icon><CloseBold /></el-icon>
            </div>
            <div class="stat-content">
              <div class="stat-value">{{ stats.outOfStockProducts }}</div>
              <div class="stat-label">缺货产品</div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 库存列表 -->
    <el-card class="table-card">
      <template #header>
        <div class="card-header">
          <span>库存列表</span>
          <el-button type="primary" @click="handleAdd">
            <el-icon><Plus /></el-icon>
            新增产品
          </el-button>
        </div>
      </template>
      
      <el-table :data="tableData" v-loading="loading" stripe>
        <el-table-column type="index" label="序号" width="60" />
        <el-table-column prop="productCode" label="产品编码" width="120" />
        <el-table-column prop="productName" label="产品名称" min-width="150" />
        <el-table-column prop="category" label="分类" width="100">
          <template #default="{ row }">
            <el-tag :type="getCategoryType(row.category)">{{ getCategoryText(row.category) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="currentStock" label="当前库存" width="100" align="right" />
        <el-table-column prop="safetyStock" label="安全库存" width="100" align="right" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" effect="light">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="unitPrice" label="单价" width="100" align="right">
          <template #default="{ row }">
            ¥{{ formatAmount(row.unitPrice) }}
          </template>
        </el-table-column>
        <el-table-column prop="totalValue" label="库存价值" width="120" align="right">
          <template #default="{ row }">
            ¥{{ formatAmount(row.totalValue) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleEdit(row)">编辑</el-button>
            <el-button size="small" type="primary" @click="handleOptimize(row)">优化</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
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

    <!-- AI优化结果 -->
    <div v-if="optimizationResult" class="optimization-result">
      <el-card>
        <template #header>
          <div class="card-header">
            <span>AI库存优化结果</span>
            <el-button text @click="optimizationResult = null">关闭</el-button>
          </div>
        </template>
        <div class="result-content">
          <el-row :gutter="20">
            <el-col :span="8">
              <div class="result-item">
                <div class="result-label">优化前成本</div>
                <div class="result-value">¥{{ formatAmount(optimizationResult.beforeCost) }}</div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="result-item">
                <div class="result-label">优化后成本</div>
                <div class="result-value success">¥{{ formatAmount(optimizationResult.afterCost) }}</div>
              </div>
            </el-col>
            <el-col :span="8">
              <div class="result-item">
                <div class="result-label">节省成本</div>
                <div class="result-value success">¥{{ formatAmount(optimizationResult.savings) }}</div>
              </div>
            </el-col>
          </el-row>
          <div class="recommendations">
            <h4>优化建议：</h4>
            <ul>
              <li v-for="(rec, index) in optimizationResult.recommendations" :key="index">
                {{ rec }}
              </li>
            </ul>
          </div>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useInventoryOptimization } from '@/composables/useInventoryOptimization'
import { ElMessage, ElMessageBox } from 'element-plus'

// 使用组合式API
const { optimizationData, loading, runOptimizationAnalysis } = useInventoryOptimization()

// 响应式数据
const searchForm = reactive({
  productName: '',
  category: '',
  status: ''
})

const stats = reactive({
  totalProducts: 0,
  totalValue: 0,
  warningProducts: 0,
  outOfStockProducts: 0
})

const tableData = ref<any[]>([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)
const optimizationResult = ref<any>(null)

// 方法
const handleSearch = () => {
  currentPage.value = 1
  fetchData()
}

const resetSearch = () => {
  Object.assign(searchForm, {
    productName: '',
    category: '',
    status: ''
  })
  handleSearch()
}

const fetchData = async () => {
  try {
    // 模拟API调用
    loading.value = true
    await new Promise(resolve => setTimeout(resolve, 1000))
    
    // 模拟数据
    tableData.value = [
      {
        id: 1,
        productCode: 'P001',
        productName: '产品A',
        category: 'raw',
        currentStock: 150,
        safetyStock: 100,
        status: 'sufficient',
        unitPrice: 50,
        totalValue: 7500
      },
      {
        id: 2,
        productCode: 'P002',
        productName: '产品B',
        category: 'finished',
        currentStock: 80,
        safetyStock: 120,
        status: 'warning',
        unitPrice: 120,
        totalValue: 9600
      },
      {
        id: 3,
        productCode: 'P003',
        productName: '产品C',
        category: 'semi',
        currentStock: 0,
        safetyStock: 50,
        status: 'out',
        unitPrice: 80,
        totalValue: 0
      }
    ]
    
    // 更新统计信息
    stats.totalProducts = tableData.value.length
    stats.totalValue = tableData.value.reduce((sum, item) => sum + item.totalValue, 0)
    stats.warningProducts = tableData.value.filter(item => item.status === 'warning').length
    stats.outOfStockProducts = tableData.value.filter(item => item.status === 'out').length
    
    total.value = tableData.value.length
  } catch (error) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

const runOptimization = async () => {
  try {
    const result = await runOptimizationAnalysis({
      goal: 'cost_reduction',
      products: tableData.value
    })
    
    optimizationResult.value = {
      beforeCost: 150000,
      afterCost: 120000,
      savings: 30000,
      recommendations: [
        '优化产品A的订货批量，减少库存成本',
        '调整产品B的安全库存水平，降低缺货风险',
        '建立产品C的预警机制，及时补货'
      ]
    }
    
    ElMessage.success('AI库存优化完成')
  } catch (error) {
    ElMessage.error('优化分析失败')
  }
}

const handleAdd = () => {
  ElMessage.info('新增功能开发中...')
}

const handleEdit = (row: any) => {
  ElMessage.info(`编辑产品: ${row.productName}`)
}

const handleOptimize = async (row: any) => {
  try {
    const result = await runOptimizationAnalysis({
      goal: 'single_product',
      products: [row]
    })
    
    optimizationResult.value = {
      beforeCost: row.totalValue,
      afterCost: row.totalValue * 0.8,
      savings: row.totalValue * 0.2,
      recommendations: [`优化${row.productName}的库存策略，预计可节省20%成本`]
    }
    
    ElMessage.success('产品优化分析完成')
  } catch (error) {
    ElMessage.error('优化分析失败')
  }
}

const handleDelete = async (row: any) => {
  try {
    await ElMessageBox.confirm(`确定删除产品"${row.productName}"吗？`, '提示', {
      type: 'warning'
    })
    
    ElMessage.success('删除成功')
    fetchData()
  } catch {
    // 用户取消删除
  }
}

const exportData = () => {
  ElMessage.info('导出功能开发中...')
}

const handleSizeChange = (val: number) => {
  pageSize.value = val
  fetchData()
}

const handleCurrentChange = (val: number) => {
  currentPage.value = val
  fetchData()
}

const formatAmount = (amount: number) => {
  return amount.toLocaleString('zh-CN')
}

const getCategoryType = (category: string) => {
  const types: Record<string, string> = {
    raw: 'primary',
    semi: 'warning',
    finished: 'success'
  }
  return types[category] || 'info'
}

const getCategoryText = (category: string) => {
  const texts: Record<string, string> = {
    raw: '原材料',
    semi: '半成品',
    finished: '成品'
  }
  return texts[category] || category
}

const getStatusType = (status: string) => {
  const types: Record<string, string> = {
    sufficient: 'success',
    warning: 'warning',
    out: 'danger'
  }
  return types[status] || 'info'
}

const getStatusText = (status: string) => {
  const texts: Record<string, string> = {
    sufficient: '充足',
    warning: '预警',
    out: '缺货'
  }
  return texts[status] || status
}

// 生命周期
onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.inventory-container {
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

.search-card {
  margin-bottom: 24px;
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

.stat-card.value {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-card.warning {
  background: linear-gradient(135deg, #ffd89b 0%, #19547b 100%);
}

.stat-card.out {
  background: linear-gradient(135deg, #ff6b6b 0%, #ee5a24 100%);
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
  font-size: 28px;
  font-weight: 700;
  margin-bottom: 4px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
}

.table-card {
  margin-bottom: 24px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.pagination-container {
  margin-top: 16px;
  text-align: right;
}

.optimization-result {
  margin-top: 24px;
}

.result-content {
  padding: 0 20px;
}

.result-item {
  text-align: center;
  padding: 16px;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
}

.result-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 8px;
}

.result-value {
  font-size: 24px;
  font-weight: 700;
  color: #303133;
}

.result-value.success {
  color: #67c23a;
}

.recommendations {
  margin-top: 20px;
  padding: 16px;
  background: #f8f9fa;
  border-radius: 4px;
}

.recommendations h4 {
  margin: 0 0 12px 0;
  color: #303133;
}

.recommendations ul {
  margin: 0;
  padding-left: 20px;
}

.recommendations li {
  margin-bottom: 8px;
  color: #606266;
  line-height: 1.5;
}

@media (max-width: 768px) {
  .inventory-container {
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
}
</style>