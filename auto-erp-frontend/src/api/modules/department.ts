import request from '@/utils/request'

// 部门接口类型定义
export interface Department {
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
  createTime?: string
  updateTime?: string
}

// 部门API接口
export const departmentApi = {
  // 创建部门
  createDepartment: (data: Department) => 
    request.post<Department>('/api/departments', data),
  
  // 更新部门
  updateDepartment: (id: number, data: Department) => 
    request.put<Department>(`/api/departments/${id}`, data),
  
  // 删除部门
  deleteDepartment: (id: number) => 
    request.delete(`/api/departments/${id}`),
  
  // 根据ID查询部门
  getDepartmentById: (id: number) => 
    request.get<Department>(`/api/departments/${id}`),
  
  // 根据编码查询部门
  getDepartmentByCode: (code: string) => 
    request.get<Department>(`/api/departments/code/${code}`),
  
  // 查询所有部门列表
  getAllDepartments: () => 
    request.get<Department[]>('/api/departments'),
  
  // 查询部门树形结构
  getDepartmentTree: () => 
    request.get<Department[]>('/api/departments/tree'),
  
  // 查询子部门列表
  getChildrenDepartments: (parentId: number) => 
    request.get<Department[]>(`/api/departments/${parentId}/children`),
  
  // 设置部门负责人
  setDepartmentManager: (departmentId: number, managerId: number) => 
    request.put(`/api/departments/${departmentId}/manager/${managerId}`),
  
  // 检查部门编码是否可用
  checkDepartmentCode: (code: string, excludeId?: number) => 
    request.get<boolean>('/api/departments/check-code', { 
      params: { code, excludeId } 
    }),
  
  // 检查部门名称是否可用
  checkDepartmentName: (name: string, excludeId?: number) => 
    request.get<boolean>('/api/departments/check-name', { 
      params: { name, excludeId } 
    })
}