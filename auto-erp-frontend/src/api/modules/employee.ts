import request from '@/utils/request'

/**
 * 员工接口类型定义
 */
export interface Employee {
  id?: number
  employeeNumber: string
  name: string
  gender: '男' | '女'
  birthDate?: string
  idCard?: string
  phone?: string
  email?: string
  department?: {
    id: number
    name: string
  }
  position?: string
  hireDate?: string
  resignDate?: string
  resignReason?: string
  status: '在职' | '离职' | '休假'
  salary?: number
  createTime?: string
  updateTime?: string
}

/**
 * 员工分页查询参数
 */
export interface EmployeeQueryParams {
  page?: number
  size?: number
  sort?: string
  name?: string
  departmentId?: number
  status?: string
}

/**
 * 员工API接口
 */
export const employeeApi = {
  /**
   * 创建员工
   */
  createEmployee: (employee: Employee) => 
    request.post('/api/v1/employees', employee),

  /**
   * 更新员工信息
   */
  updateEmployee: (id: number, employee: Employee) => 
    request.put(`/api/v1/employees/${id}`, employee),

  /**
   * 删除员工
   */
  deleteEmployee: (id: number) => 
    request.delete(`/api/v1/employees/${id}`),

  /**
   * 根据ID查询员工
   */
  getEmployeeById: (id: number) => 
    request.get(`/api/v1/employees/${id}`),

  /**
   * 分页查询员工列表
   */
  getEmployees: (params: EmployeeQueryParams) => 
    request.get('/api/v1/employees', { params }),

  /**
   * 根据部门ID查询员工列表
   */
  getEmployeesByDepartmentId: (departmentId: number) => 
    request.get(`/api/v1/employees/department/${departmentId}`),

  /**
   * 根据状态查询员工列表
   */
  getEmployeesByStatus: (status: string) => 
    request.get(`/api/v1/employees/status/${status}`),

  /**
   * 根据姓名搜索员工
   */
  searchEmployeesByName: (name: string) => 
    request.get('/api/v1/employees/search', { params: { name } }),

  /**
   * 检查员工编号是否存在
   */
  checkEmployeeNumberExists: (employeeNumber: string) => 
    request.get('/api/v1/employees/check-employee-number', { 
      params: { employeeNumber } 
    }),

  /**
   * 员工离职
   */
  resignEmployee: (id: number, resignReason: string) => 
    request.post(`/api/v1/employees/${id}/resign`, { resignReason })
}