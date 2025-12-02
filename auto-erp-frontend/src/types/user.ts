/**
 * 用户信息接口
 */
export interface UserInfo {
  id: number;
  username: string;
  email: string;
  phone?: string;
  avatar?: string;
  role: 'admin' | 'user' | 'manager';
  userType?: number; // 0-普通用户, 1-管理员, 2-超级管理员
  department?: string;
  position?: string;
  status: 'active' | 'inactive';
  lastLoginTime?: string;
  createTime: string;
  updateTime: string;
}

/**
 * 登录请求参数
 */
export interface LoginRequest {
  username: string;
  password: string;
  rememberMe?: boolean;
}

/**
 * 登录响应数据
 */
export interface LoginResponse {
  token: string;
  userInfo: UserInfo;
  permissions: string[];
  expiresIn: number;
}

/**
 * 注册请求参数
 */
export interface RegisterRequest {
  username: string;
  email: string;
  password: string;
  phone?: string;
  department?: string;
  position?: string;
}

/**
 * 修改密码请求参数
 */
export interface ChangePasswordRequest {
  oldPassword: string;
  newPassword: string;
}

/**
 * 重置密码请求参数
 */
export interface ResetPasswordRequest {
  email: string;
  code: string;
  newPassword: string;
}

/**
 * 用户列表查询参数
 */
export interface UserQueryParams {
  page?: number;
  size?: number;
  username?: string;
  email?: string;
  role?: string;
  department?: string;
  status?: string;
}

/**
 * 用户列表响应数据
 */
export interface UserListResponse {
  items: UserInfo[];
  total: number;
  page: number;
  size: number;
}

/**
 * 角色信息
 */
export interface RoleInfo {
  id: number;
  name: string;
  code: string;
  description?: string;
  permissions: string[];
  createTime: string;
  updateTime: string;
}

/**
 * 权限信息
 */
export interface PermissionInfo {
  id: number;
  name: string;
  code: string;
  type: 'menu' | 'button' | 'api';
  parentId?: number;
  path?: string;
  icon?: string;
  sort: number;
  description?: string;
}

/**
 * 部门信息
 */
export interface DepartmentInfo {
  id: number;
  name: string;
  code: string;
  parentId?: number;
  managerId?: number;
  managerName?: string;
  description?: string;
  sort: number;
  createTime: string;
  updateTime: string;
}

/**
 * 用户统计信息
 */
export interface UserStats {
  totalUsers: number;
  activeUsers: number;
  inactiveUsers: number;
  todayLogin: number;
  weekLogin: number;
  monthLogin: number;
}

/**
 * 登录日志
 */
export interface LoginLog {
  id: number;
  userId: number;
  username: string;
  ip: string;
  location?: string;
  userAgent?: string;
  loginTime: string;
  status: 'success' | 'failed';
  reason?: string;
}

/**
 * 操作日志
 */
export interface OperationLog {
  id: number;
  userId: number;
  username: string;
  module: string;
  operation: string;
  method: string;
  params?: string;
  ip: string;
  location?: string;
  userAgent?: string;
  operationTime: string;
  status: 'success' | 'failed';
  errorMessage?: string;
  duration: number;
}