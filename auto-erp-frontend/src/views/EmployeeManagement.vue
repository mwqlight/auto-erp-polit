<template>
  <div class="employee-management">
    <div class="header">
      <h2>员工管理</h2>
      <el-button type="primary" @click="openEmployeeDialog">
        <el-icon><Plus /></el-icon>
        新增员工
      </el-button>
    </div>

    <!-- 搜索区域 -->
    <div class="search-area">
      <el-form :model="searchForm" inline>
        <el-form-item label="员工姓名">
          <el-input 
            v-model="searchForm.name" 
            placeholder="请输入员工姓名"
            clearable
            @clear="handleSearch"
            @keyup.enter="handleSearch"
          />
        </el-form-item>
        <el-form-item label="部门">
          <el-select 
            v-model="searchForm.departmentId" 
            placeholder="请选择部门"
            clearable
            @change="handleSearch"
          >
            <el-option 
              v-for="dept in departmentOptions" 
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态">
          <el-select 
            v-model="searchForm.status" 
            placeholder="请选择状态"
            clearable
            @change="handleSearch"
          >
            <el-option label="在职" value="在职" />
            <el-option label="离职" value="离职" />
            <el-option label="休假" value="休假" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
          <el-button @click="handleReset">
            <el-icon><Refresh /></el-icon>
            重置
          </el-button>
        </el-form-item>
      </el-form>
    </div>

    <!-- 员工表格 -->
    <div class="table-area">
      <el-table 
        :data="employeeList" 
        v-loading="loading"
        stripe
        border
      >
        <el-table-column type="index" label="序号" width="60" align="center" />
        <el-table-column prop="employeeNumber" label="员工编号" width="120" />
        <el-table-column prop="name" label="姓名" width="100" />
        <el-table-column prop="gender" label="性别" width="80" align="center">
          <template #default="{ row }">
            <el-tag :type="row.gender === '男' ? 'primary' : 'success'">
              {{ row.gender }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号" width="130" />
        <el-table-column prop="email" label="邮箱" min-width="180" />
        <el-table-column prop="department.name" label="部门" width="120" />
        <el-table-column prop="position" label="职位" width="120" />
        <el-table-column prop="status" label="状态" width="80" align="center">
          <template #default="{ row }">
            <el-tag 
              :type="row.status === '在职' ? 'success' : row.status === '离职' ? 'danger' : 'warning'"
            >
              {{ row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="salary" label="薪资" width="100" align="right">
          <template #default="{ row }">
            {{ row.salary ? `¥${row.salary.toLocaleString()}` : '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="hireDate" label="入职日期" width="120">
          <template #default="{ row }">
            {{ row.hireDate ? formatDate(row.hireDate) : '-' }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button 
              size="small" 
              type="primary" 
              link
              @click="editEmployee(row)"
            >
              编辑
            </el-button>
            <el-button 
              v-if="row.status === '在职'"
              size="small" 
              type="warning" 
              link
              @click="openResignDialog(row)"
            >
              离职
            </el-button>
            <el-button 
              size="small" 
              type="danger" 
              link
              @click="deleteEmployee(row)"
            >
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.current"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>

    <!-- 员工表单对话框 -->
    <el-dialog
      v-model="employeeDialog.visible"
      :title="employeeDialog.isEdit ? '编辑员工' : '新增员工'"
      width="600px"
      :before-close="handleDialogClose"
    >
      <el-form
        ref="employeeFormRef"
        :model="employeeForm"
        :rules="employeeFormRules"
        label-width="100px"
      >
        <el-form-item label="员工编号" prop="employeeNumber">
          <el-input 
            v-model="employeeForm.employeeNumber" 
            placeholder="请输入员工编号"
            :disabled="employeeDialog.isEdit"
            @blur="checkEmployeeNumber"
          />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="employeeForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="employeeForm.gender">
            <el-radio label="男">男</el-radio>
            <el-radio label="女">女</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="出生日期" prop="birthDate">
          <el-date-picker
            v-model="employeeForm.birthDate"
            type="date"
            placeholder="选择出生日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="身份证号" prop="idCard">
          <el-input v-model="employeeForm.idCard" placeholder="请输入身份证号" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="employeeForm.phone" placeholder="请输入手机号" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="employeeForm.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="部门" prop="departmentId">
          <el-select 
            v-model="employeeForm.departmentId" 
            placeholder="请选择部门"
            style="width: 100%"
          >
            <el-option 
              v-for="dept in departmentOptions" 
              :key="dept.id"
              :label="dept.name"
              :value="dept.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="职位" prop="position">
          <el-input v-model="employeeForm.position" placeholder="请输入职位" />
        </el-form-item>
        <el-form-item label="薪资" prop="salary">
          <el-input-number 
            v-model="employeeForm.salary" 
            :min="0" 
            :precision="2"
            style="width: 100%"
            placeholder="请输入薪资"
          />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="employeeForm.status" placeholder="请选择状态">
            <el-option label="在职" value="在职" />
            <el-option label="休假" value="休假" />
            <el-option label="离职" value="离职" />
          </el-select>
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="employeeDialog.visible = false">取消</el-button>
        <el-button 
          type="primary" 
          :loading="employeeDialog.loading"
          @click="submitEmployeeForm"
        >
          确定
        </el-button>
      </template>
    </el-dialog>

    <!-- 离职对话框 -->
    <el-dialog
      v-model="resignDialog.visible"
      title="员工离职"
      width="400px"
    >
      <el-form :model="resignForm" label-width="80px">
        <el-form-item label="离职原因">
          <el-input
            v-model="resignForm.resignReason"
            type="textarea"
            :rows="3"
            placeholder="请输入离职原因"
          />
        </el-form-item>
      </el-form>
      
      <template #footer>
        <el-button @click="resignDialog.visible = false">取消</el-button>
        <el-button 
          type="warning" 
          :loading="resignDialog.loading"
          @click="submitResignForm"
        >
          确认离职
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, nextTick } from 'vue'
import { ElMessage, ElMessageBox, type FormInstance, type FormRules } from 'element-plus'
import { Plus, Search, Refresh } from '@element-plus/icons-vue'
import { employeeApi, type Employee } from '@/api/modules/employee'
import { departmentApi, type Department } from '@/api/modules/department'

// 响应式数据
const loading = ref(false)
const employeeList = ref<Employee[]>([])
const departmentOptions = ref<Department[]>([])

// 搜索表单
const searchForm = reactive({
  name: '',
  departmentId: undefined as number | undefined,
  status: ''
})

// 分页配置
const pagination = reactive({
  current: 1,
  size: 10,
  total: 0
})

// 员工对话框
const employeeDialog = reactive({
  visible: false,
  isEdit: false,
  loading: false
})

// 员工表单
const employeeFormRef = ref<FormInstance>()
const employeeForm = reactive({
  id: undefined as number | undefined,
  employeeNumber: '',
  name: '',
  gender: '男' as '男' | '女',
  birthDate: '',
  idCard: '',
  phone: '',
  email: '',
  departmentId: undefined as number | undefined,
  position: '',
  salary: undefined as number | undefined,
  status: '在职' as '在职' | '离职' | '休假'
})

// 表单验证规则
const employeeFormRules: FormRules = {
  employeeNumber: [
    { required: true, message: '请输入员工编号', trigger: 'blur' },
    { min: 3, max: 20, message: '员工编号长度在3-20个字符', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 20, message: '姓名长度在2-20个字符', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  email: [
    { type: 'email', message: '请输入正确的邮箱地址', trigger: 'blur' }
  ],
  departmentId: [
    { required: true, message: '请选择部门', trigger: 'change' }
  ],
  position: [
    { required: true, message: '请输入职位', trigger: 'blur' }
  ]
}

// 离职对话框
const resignDialog = reactive({
  visible: false,
  loading: false
})

const resignForm = reactive({
  employeeId: undefined as number | undefined,
  resignReason: ''
})

// 生命周期
onMounted(() => {
  loadEmployees()
  loadDepartments()
})

// 加载员工数据
const loadEmployees = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.current - 1,
      size: pagination.size,
      sort: 'id',
      ...searchForm
    }
    
    const response = await employeeApi.getEmployees(params)
    if (response.data.code === 200) {
      employeeList.value = response.data.data
      pagination.total = response.data.total
    }
  } catch (error: any) {
    console.error('加载员工数据失败:', error)
    ElMessage.error(error.response?.data?.message || '加载员工数据失败')
    // 降级方案：使用模拟数据
    employeeList.value = getMockEmployees()
    pagination.total = employeeList.value.length
  } finally {
    loading.value = false
  }
}

// 加载部门数据
const loadDepartments = async () => {
  try {
    const response = await departmentApi.getDepartmentList()
    if (response.data.code === 200) {
      departmentOptions.value = response.data.data
    }
  } catch (error: any) {
    console.error('加载部门数据失败:', error)
    // 降级方案：使用模拟数据
    departmentOptions.value = getMockDepartments()
  }
}

// 搜索
const handleSearch = () => {
  pagination.current = 1
  loadEmployees()
}

// 重置搜索
const handleReset = () => {
  Object.assign(searchForm, {
    name: '',
    departmentId: undefined,
    status: ''
  })
  handleSearch()
}

// 分页大小改变
const handleSizeChange = (size: number) => {
  pagination.size = size
  pagination.current = 1
  loadEmployees()
}

// 当前页改变
const handleCurrentChange = (current: number) => {
  pagination.current = current
  loadEmployees()
}

// 打开员工对话框
const openEmployeeDialog = () => {
  employeeDialog.visible = true
  employeeDialog.isEdit = false
  resetEmployeeForm()
}

// 编辑员工
const editEmployee = (employee: Employee) => {
  employeeDialog.visible = true
  employeeDialog.isEdit = true
  
  Object.assign(employeeForm, {
    id: employee.id,
    employeeNumber: employee.employeeNumber,
    name: employee.name,
    gender: employee.gender,
    birthDate: employee.birthDate,
    idCard: employee.idCard,
    phone: employee.phone,
    email: employee.email,
    departmentId: employee.department?.id,
    position: employee.position,
    salary: employee.salary,
    status: employee.status
  })
}

// 重置员工表单
const resetEmployeeForm = () => {
  Object.assign(employeeForm, {
    id: undefined,
    employeeNumber: '',
    name: '',
    gender: '男',
    birthDate: '',
    idCard: '',
    phone: '',
    email: '',
    departmentId: undefined,
    position: '',
    salary: undefined,
    status: '在职'
  })
  
  nextTick(() => {
    employeeFormRef.value?.clearValidate()
  })
}

// 检查员工编号是否存在
const checkEmployeeNumber = async () => {
  if (!employeeForm.employeeNumber || employeeDialog.isEdit) return
  
  try {
    const response = await employeeApi.checkEmployeeNumberExists(employeeForm.employeeNumber)
    if (response.data.code === 200 && response.data.data.exists) {
      ElMessage.warning('员工编号已存在')
      employeeForm.employeeNumber = ''
    }
  } catch (error: any) {
    console.error('检查员工编号失败:', error)
  }
}

// 提交员工表单
const submitEmployeeForm = async () => {
  if (!employeeFormRef.value) return
  
  const valid = await employeeFormRef.value.validate()
  if (!valid) return
  
  employeeDialog.loading = true
  
  try {
    const employeeData: Employee = {
      employeeNumber: employeeForm.employeeNumber,
      name: employeeForm.name,
      gender: employeeForm.gender,
      birthDate: employeeForm.birthDate,
      idCard: employeeForm.idCard,
      phone: employeeForm.phone,
      email: employeeForm.email,
      department: departmentOptions.value.find(d => d.id === employeeForm.departmentId),
      position: employeeForm.position,
      salary: employeeForm.salary,
      status: employeeForm.status
    }
    
    if (employeeDialog.isEdit && employeeForm.id) {
      await employeeApi.updateEmployee(employeeForm.id, employeeData)
      ElMessage.success('员工更新成功')
    } else {
      await employeeApi.createEmployee(employeeData)
      ElMessage.success('员工创建成功')
    }
    
    employeeDialog.visible = false
    loadEmployees()
  } catch (error: any) {
    console.error('操作失败:', error)
    ElMessage.error(error.response?.data?.message || '操作失败')
  } finally {
    employeeDialog.loading = false
  }
}

// 删除员工
const deleteEmployee = async (employee: Employee) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除员工 "${employee.name}" 吗？此操作不可恢复。`,
      '删除确认',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    
    if (employee.id) {
      await employeeApi.deleteEmployee(employee.id)
      ElMessage.success('员工删除成功')
      loadEmployees()
    }
  } catch (error: any) {
    if (error !== 'cancel') {
      console.error('删除员工失败:', error)
      ElMessage.error(error.response?.data?.message || '删除员工失败')
    }
  }
}

// 打开离职对话框
const openResignDialog = (employee: Employee) => {
  resignDialog.visible = true
  resignForm.employeeId = employee.id
  resignForm.resignReason = ''
}

// 提交离职表单
const submitResignForm = async () => {
  if (!resignForm.employeeId || !resignForm.resignReason.trim()) {
    ElMessage.warning('请输入离职原因')
    return
  }
  
  resignDialog.loading = true
  
  try {
    await employeeApi.resignEmployee(resignForm.employeeId, resignForm.resignReason)
    ElMessage.success('员工离职成功')
    resignDialog.visible = false
    loadEmployees()
  } catch (error: any) {
    console.error('员工离职失败:', error)
    ElMessage.error(error.response?.data?.message || '员工离职失败')
  } finally {
    resignDialog.loading = false
  }
}

// 对话框关闭处理
const handleDialogClose = (done: () => void) => {
  ElMessageBox.confirm('确定要关闭吗？已填写的内容将不会保存。', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    done()
  }).catch(() => {
    // 取消关闭
  })
}

// 日期格式化
const formatDate = (dateStr: string) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleDateString()
}

// 模拟数据（降级方案）
const getMockEmployees = (): Employee[] => {
  return [
    {
      id: 1,
      employeeNumber: 'EMP001',
      name: '张三',
      gender: '男',
      phone: '13800138001',
      email: 'zhangsan@company.com',
      department: { id: 1, name: '技术部' },
      position: '软件工程师',
      salary: 15000,
      status: '在职',
      hireDate: '2023-01-15'
    },
    {
      id: 2,
      employeeNumber: 'EMP002',
      name: '李四',
      gender: '女',
      phone: '13800138002',
      email: 'lisi@company.com',
      department: { id: 2, name: '人事部' },
      position: '人事专员',
      salary: 12000,
      status: '在职',
      hireDate: '2023-03-20'
    }
  ]
}

const getMockDepartments = (): Department[] => {
  return [
    { id: 1, name: '技术部', code: 'TECH', parentId: null, managerId: null },
    { id: 2, name: '人事部', code: 'HR', parentId: null, managerId: null },
    { id: 3, name: '财务部', code: 'FINANCE', parentId: null, managerId: null }
  ]
}
</script>

<style scoped>
.employee-management {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.search-area {
  background: #f5f7fa;
  padding: 20px;
  border-radius: 4px;
  margin-bottom: 20px;
}

.table-area {
  background: white;
  border-radius: 4px;
  overflow: hidden;
}

.pagination {
  display: flex;
  justify-content: flex-end;
  padding: 20px;
  background: white;
}
</style>