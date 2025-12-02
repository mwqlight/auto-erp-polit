import apiClient from '../index';
import type {
  UserInfo,
  LoginRequest,
  LoginResponse,
  RegisterRequest,
  ChangePasswordRequest,
  ResetPasswordRequest,
  UserQueryParams,
  UserListResponse,
  RoleInfo,
  PermissionInfo,
  DepartmentInfo,
  UserStats,
  LoginLog,
  OperationLog
} from '../../types/user';

/**
 * 用户认证相关API
 */
export const userApi = {
  /**
   * 用户登录
   */
  async login(data: LoginRequest): Promise<LoginResponse> {
    const response = await apiClient.post<LoginResponse>('/api/v1/auth/login', data);
    return response.data;
  },

  /**
   * 用户注册
   */
  async register(data: RegisterRequest): Promise<void> {
    await apiClient.post('/api/v1/auth/register', data);
  },

  /**
   * 用户退出登录
   */
  async logout(): Promise<void> {
    await apiClient.post('/api/v1/auth/logout');
  },

  /**
   * 刷新token
   */
  async refreshToken(): Promise<{ token: string; expiresIn: number }> {
    const response = await apiClient.post<{ token: string; expiresIn: number }>('/api/v1/auth/refresh');
    return response.data;
  },

  /**
   * 获取当前用户信息
   */
  async getUserInfo(): Promise<UserInfo> {
    const response = await apiClient.get<UserInfo>('/api/v1/user/info');
    return response.data;
  },

  /**
   * 更新用户信息
   */
  async updateUserInfo(data: Partial<UserInfo>): Promise<UserInfo> {
    const response = await apiClient.put<UserInfo>('/api/v1/user/info', data);
    return response.data;
  },

  /**
   * 修改密码
   */
  async changePassword(data: ChangePasswordRequest): Promise<void> {
    await apiClient.put('/api/v1/user/password', data);
  },

  /**
   * 发送重置密码邮件
   */
  async sendResetPasswordEmail(email: string): Promise<void> {
    await apiClient.post('/api/v1/auth/reset-password/email', { email });
  },

  /**
   * 重置密码
   */
  async resetPassword(data: ResetPasswordRequest): Promise<void> {
    await apiClient.post('/api/v1/auth/reset-password', data);
  },

  /**
   * 获取用户权限列表
   */
  async getPermissions(): Promise<string[]> {
    const response = await apiClient.get<string[]>('/api/v1/user/permissions');
    return response.data;
  },

  /**
   * 获取用户列表
   */
  async getUserList(params: UserQueryParams): Promise<UserListResponse> {
    const response = await apiClient.get<UserListResponse>('/api/v1/user/list', { params });
    return response.data;
  },

  /**
   * 创建用户
   */
  async createUser(data: Partial<UserInfo>): Promise<UserInfo> {
    const response = await apiClient.post<UserInfo>('/api/v1/user', data);
    return response.data;
  },

  /**
   * 更新用户
   */
  async updateUser(id: number, data: Partial<UserInfo>): Promise<UserInfo> {
    const response = await apiClient.put<UserInfo>(`/api/v1/user/${id}`, data);
    return response.data;
  },

  /**
   * 删除用户
   */
  async deleteUser(id: number): Promise<void> {
    await apiClient.delete(`/api/v1/user/${id}`);
  },

  /**
   * 获取角色列表
   */
  async getRoles(): Promise<RoleInfo[]> {
    const response = await apiClient.get<RoleInfo[]>('/api/v1/user/roles');
    return response.data;
  },

  /**
   * 获取权限列表
   */
  async getPermissionList(): Promise<PermissionInfo[]> {
    const response = await apiClient.get<PermissionInfo[]>('/api/v1/user/permission-list');
    return response.data;
  },

  /**
   * 获取部门列表
   */
  async getDepartments(): Promise<DepartmentInfo[]> {
    const response = await apiClient.get<DepartmentInfo[]>('/api/v1/user/departments');
    return response.data;
  },

  /**
   * 获取用户统计信息
   */
  async getUserStats(): Promise<UserStats> {
    const response = await apiClient.get<UserStats>('/api/v1/user/stats');
    return response.data;
  },

  /**
   * 获取登录日志
   */
  async getLoginLogs(params: {
    page?: number;
    size?: number;
    username?: string;
    startTime?: string;
    endTime?: string;
    status?: string;
  }): Promise<{ items: LoginLog[]; total: number }> {
    const response = await apiClient.get<{ items: LoginLog[]; total: number }>('/api/v1/user/login-logs', { params });
    return response.data;
  },

  /**
   * 获取操作日志
   */
  async getOperationLogs(params: {
    page?: number;
    size?: number;
    username?: string;
    module?: string;
    operation?: string;
    startTime?: string;
    endTime?: string;
    status?: string;
  }): Promise<{ items: OperationLog[]; total: number }> {
    const response = await apiClient.get<{ items: OperationLog[]; total: number }>('/api/v1/user/operation-logs', { params });
    return response.data;
  },

  /**
   * 上传用户头像
   */
  async uploadAvatar(file: File): Promise<{ url: string }> {
    const formData = new FormData();
    formData.append('file', file);
    
    const response = await apiClient.post<{ url: string }>('/api/v1/user/avatar', formData, {
      headers: {
        'Content-Type': 'multipart/form-data'
      }
    });
    return response.data;
  },

  /**
   * 健康检查
   */
  async healthCheck(): Promise<{ status: string; timestamp: string }> {
    const response = await apiClient.get<{ status: string; timestamp: string }>('/api/v1/user/health');
    return response.data;
  }
};