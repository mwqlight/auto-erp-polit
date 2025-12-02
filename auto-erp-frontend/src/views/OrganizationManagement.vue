<template>
  <div class="organization-management">
    <!-- 页面标题 -->
    <div class="page-header">
      <h1 class="page-title">组织架构管理</h1>
      <p class="page-description">管理企业部门、员工和职位信息</p>
    </div>

    <!-- 部门管理 -->
    <el-card class="department-section">
      <template #header>
        <div class="card-header">
          <span>部门管理</span>
          <el-button type="primary" @click="showAddDepartmentDialog">
            <el-icon><Plus /></el-icon>
            新增部门
          </el-button>
        </div>
      </template>

      <!-- 部门树形表格 -->
      <el-table
        :data="departmentList"
        row-key="id"
        :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
        v-loading="departmentLoading"
      >
        <el-table-column prop="name" label="部门名称" min-width="200">
          <template #default="{ row }">
            <span class="department-name">{{ row.name }}</span>
            <span class="department-code">({{ row.code }})</span>
          </template>
        </el-table-column>
        
        <el-table-column prop="manager" label="负责人" min-width="120">
          <template #default="{ row }">
            <span v-if="row.manager">{{ row.manager.name }}</span>
            <span v-else class="text-muted">未设置</span>
          </template>
        </el-table-column>
        
        <el-table-column prop="employeeCount" label="员工数量" width="100" align="center">
          <template #default="{ row }">
            <el-tag size="small">{{ row.employeeCount || 0 }}</el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'danger'">
              {{ row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        
        <el-table-column prop="sortOrder" label="排序" width="80" align="center">
          <template #default="{ row }">
            {{ row.sortOrder }}
          </template>
        </el-table-column>
        
        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="editDepartment(row)">编辑</el-button>
            <el-button size="small" type="danger" @click="deleteDepartment(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 新增/编辑部门对话框 -->
    <el-dialog
      :title="departmentDialog.title"
      v-model="departmentDialog.visible"
      width="500px"
      @close="resetDepartmentForm"
    >
      <el-form
        ref="departmentFormRef"
        :model="departmentForm"
        :rules="departmentRules"
        label-width="80px"
      >
        <el-form-item label="部门名称" prop="name">
          <el-input v-model="departmentForm.name" placeholder="请输入部门名称" />
        </el-form-item>
        
        <el-form-item label="部门编码" prop="code">
          <el-input v-model="departmentForm.code" placeholder="请输入部门编码" />
        </el-form-item>
        
        <el-form-item label="上级部门" prop="parentId">
          <el-select v-model="departmentForm.parentId" placeholder="请选择上级部门" clearable>
            <el-option
              v-for="dept in parentDepartments"
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        
        <el-form-item label="部门描述" prop="description">
          <el-input
            v-model="departmentForm.description"
            type="textarea"
            :rows="3"
            placeholder="请输入部门描述"
          />
        </el-form-item>
        
        <el-form-item label="排序号" prop="sortOrder">
          <el-input-number v-model="departmentForm.sortOrder" :min="0" />
        </el-form-item>
        
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="departmentForm.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="departmentDialog.visible = false">取消</el-button>
        <el-button type="primary" @click="submitDepartmentForm" :loading="departmentDialog.loading">
          确定
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Plus } from '@element-plus/icons-vue'
import { departmentApi, type Department } from '@/api/modules/department'

// 部门接口定义
interface Department {
  id?: number
  name: string
  code: string
  parentId?: number
  description: string
  sortOrder: number
  status: number
  manager?: any
  employeeCount?: number
  children?: Department[]
}

// 响应式数据
const departmentList = ref<Department[]>([])
const departmentLoading = ref(false)
const departmentFormRef = ref<FormInstance>()

// 部门表单数据
const departmentForm = reactive<Department>({
  name: '',
  code: '',
  parentId: undefined,
  description: '',
  sortOrder: 0,
  status: 1
})

// 对话框状态
const departmentDialog = reactive({
  visible: false,
  title: '新增部门',
  loading: false,
  isEdit: false
})

// 表单验证规则
const departmentRules: FormRules = {
  name: [
    { required: true, message: '请输入部门名称', trigger: 'blur' },
    { min: 2, max: 50, message: '部门名称长度在 2 到 50 个字符', trigger: 'blur' }
  ],
  code: [
    { required: true, message: '请输入部门编码', trigger: 'blur' },
    { pattern: /^[A-Za-z0-9_-]+$/, message: '部门编码只能包含字母、数字、下划线和横线', trigger: 'blur' }
  ]
}

// 上级部门列表（用于选择框）
const parentDepartments = ref<Department[]>([])

// 生命周期
onMounted(() => {
  loadDepartments()
})

// 加载部门数据
const loadDepartments = async () => {
  departmentLoading.value = true
  try {
    const response = await departmentApi.getDepartmentTree()
    departmentList.value = response.data || []
  } catch (error) {
    console.error('加载部门数据失败:', error)
    ElMessage.error('加载部门数据失败')
    // 降级处理：使用模拟数据
    departmentList.value = [
      {
        id: 1,
        name: '技术部',
        code: 'TECH',
        description: '负责技术研发工作',
        sortOrder: 1,
        status: 1,
        employeeCount: 15,
        children: [
          {
            id: 2,
            name: '前端开发组',
            code: 'TECH-FRONTEND',
            description: '负责前端开发工作',
            sortOrder: 1,
            status: 1,
            employeeCount: 8
          },
          {
            id: 3,
            name: '后端开发组',
            code: 'TECH-BACKEND',
            description: '负责后端开发工作',
            sortOrder: 2,
            status: 1,
            employeeCount: 7
          }
        ]
      },
      {
        id: 4,
        name: '销售部',
        code: 'SALES',
        description: '负责产品销售工作',
        sortOrder: 2,
        status: 1,
        employeeCount: 12
      },
      {
        id: 5,
        name: '财务部',
        code: 'FINANCE',
        description: '负责财务管理工作',
        sortOrder: 3,
        status: 1,
        employeeCount: 6
      }
    ]
  } finally {
    departmentLoading.value = false
  }
}

// 显示新增部门对话框
const showAddDepartmentDialog = () => {
  departmentDialog.title = '新增部门'
  departmentDialog.isEdit = false
  departmentDialog.visible = true
  resetDepartmentForm()
}

// 编辑部门
const editDepartment = (department: Department) => {
  departmentDialog.title = '编辑部门'
  departmentDialog.isEdit = true
  departmentDialog.visible = true
  
  // 填充表单数据
  Object.assign(departmentForm, department)
}

// 删除部门
const deleteDepartment = async (department: Department) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除部门 "${department.name}" 吗？此操作不可恢复。`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    
    if (department.id) {
      await departmentApi.deleteDepartment(department.id)
      ElMessage.success('部门删除成功')
      loadDepartments()
    }
  } catch (error: any) {
    if (error !== 'cancel') {
      console.error('删除部门失败:', error)
      ElMessage.error(error.response?.data?.message || '删除部门失败')
    }
  }
}

// 提交部门表单
const submitDepartmentForm = async () => {
  if (!departmentFormRef.value) return
  
  const valid = await departmentFormRef.value.validate()
  if (!valid) return
  
  departmentDialog.loading = true
  
  try {
    if (departmentDialog.isEdit && departmentForm.id) {
      // 更新部门
      await departmentApi.updateDepartment(departmentForm.id, departmentForm)
      ElMessage.success('部门更新成功')
    } else {
      // 创建部门
      await departmentApi.createDepartment(departmentForm)
      ElMessage.success('部门创建成功')
    }
    
    departmentDialog.visible = false
    loadDepartments()
  } catch (error: any) {
    console.error('操作失败:', error)
    ElMessage.error(error.response?.data?.message || '操作失败')
  } finally {
    departmentDialog.loading = false
  }
}

// 重置部门表单
const resetDepartmentForm = () => {
  Object.assign(departmentForm, {
    name: '',
    code: '',
    parentId: undefined,
    description: '',
    sortOrder: 0,
    status: 1
  })
  
  if (departmentFormRef.value) {
    departmentFormRef.value.clearValidate()
  }
}
</script>

<style scoped lang="scss">
.organization-management {
  padding: 20px;
  
  .page-header {
    margin-bottom: 24px;
    
    .page-title {
      font-size: 24px;
      font-weight: 600;
      color: #303133;
      margin: 0 0 8px 0;
    }
    
    .page-description {
      font-size: 14px;
      color: #909399;
      margin: 0;
    }
  }
  
  .department-section {
    margin-bottom: 24px;
    
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    
    .department-name {
      font-weight: 500;
    }
    
    .department-code {
      color: #909399;
      font-size: 12px;
      margin-left: 8px;
    }
  }
  
  .text-muted {
    color: #c0c4cc;
    font-style: italic;
  }
}
</style>