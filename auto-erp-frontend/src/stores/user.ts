import { defineStore } from 'pinia';
import { ref, computed } from 'vue';
import { userApi } from '../api/modules/user';
import type { UserInfo, LoginRequest, LoginResponse } from '../types/user';

/**
 * 用户状态管理
 */
export const useUserStore = defineStore('user', () => {
  // 状态
  const token = ref<string | null>(localStorage.getItem('token'));
  const userInfo = ref<UserInfo | null>(null);
  const permissions = ref<string[]>([]);
  const loading = ref(false);

  // 计算属性
  const isAuthenticated = computed(() => {
    return !!token.value && !!userInfo.value;
  });

  const isAdmin = computed(() => {
    return userInfo.value?.role === 'admin' || userInfo.value?.userType === 1 || userInfo.value?.userType === 2;
  });

  const hasPermission = computed(() => {
    return (permission: string) => {
      return isAdmin.value || permissions.value.includes(permission);
    };
  });

  // 登录
  const login = async (loginData: LoginRequest): Promise<void> => {
    try {
      loading.value = true;
      
      const response: LoginResponse = await userApi.login(loginData);
      
      // 保存token
      token.value = response.token;
      localStorage.setItem('token', response.token);
      
      // 保存用户信息
      userInfo.value = response.userInfo;
      permissions.value = response.permissions || [];
      
      // 设置请求头
      setAuthHeader(response.token);
      
    } catch (error) {
      // 登录失败时清除token
      token.value = null;
      localStorage.removeItem('token');
      throw error;
    } finally {
      loading.value = false;
    }
  };

  // 退出登录
  const logout = async (): Promise<void> => {
    try {
      // 调用退出登录API
      await userApi.logout();
    } catch (error) {
      console.error('退出登录失败:', error);
    } finally {
      // 清除本地存储
      token.value = null;
      userInfo.value = null;
      permissions.value = [];
      localStorage.removeItem('token');
      
      // 清除请求头
      clearAuthHeader();
    }
  };

  // 检查认证状态
  const checkAuthStatus = async (): Promise<void> => {
    if (!token.value) return;

    try {
      loading.value = true;
      
      // 验证token有效性
      const userInfoResponse = await userApi.getUserInfo();
      
      userInfo.value = userInfoResponse;
      
      // 获取用户权限
      const permissionResponse = await userApi.getPermissions();
      permissions.value = permissionResponse;
      
      // 更新请求头
      setAuthHeader(token.value);
      
    } catch (error) {
      console.error('认证状态检查失败:', error);
      
      // 认证失败，清除token
      token.value = null;
      localStorage.removeItem('token');
      clearAuthHeader();
    } finally {
      loading.value = false;
    }
  };

  // 更新用户信息
  const updateUserInfo = async (userData: Partial<UserInfo>): Promise<void> => {
    try {
      loading.value = true;
      
      const updatedInfo = await userApi.updateUserInfo(userData);
      userInfo.value = { ...userInfo.value, ...updatedInfo };
      
    } catch (error) {
      console.error('更新用户信息失败:', error);
      throw error;
    } finally {
      loading.value = false;
    }
  };

  // 修改密码
  const changePassword = async (passwordData: {
    oldPassword: string;
    newPassword: string;
  }): Promise<void> => {
    try {
      loading.value = true;
      
      await userApi.changePassword(passwordData);
      
    } catch (error) {
      console.error('修改密码失败:', error);
      throw error;
    } finally {
      loading.value = false;
    }
  };

  // 设置认证请求头
  const setAuthHeader = (authToken: string) => {
    // 这里可以设置axios的全局请求头
    // 在实际项目中，这应该在axios拦截器中处理
    console.log('设置认证请求头:', authToken);
  };

  // 清除认证请求头
  const clearAuthHeader = () => {
    console.log('清除认证请求头');
  };

  // 重置状态（用于测试）
  const reset = () => {
    token.value = null;
    userInfo.value = null;
    permissions.value = [];
    loading.value = false;
    localStorage.removeItem('token');
    clearAuthHeader();
  };

  return {
    // 状态
    token,
    userInfo,
    permissions,
    loading,
    
    // 计算属性
    isAuthenticated,
    isAdmin,
    hasPermission,
    
    // 方法
    login,
    logout,
    checkAuthStatus,
    updateUserInfo,
    changePassword,
    reset
  };
});