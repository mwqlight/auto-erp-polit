<template>
  <div class="main-layout">
    <!-- 侧边栏 -->
    <aside class="sidebar" :class="{ 'sidebar-collapsed': appStore.sidebar.collapsed }">
      <div class="sidebar-header">
        <div class="logo">
          <i class="el-icon-data-analysis"></i>
          <span class="logo-text" v-if="!appStore.sidebar.collapsed">企业驾驶舱</span>
        </div>
        <el-button
          type="text"
          class="collapse-btn"
          @click="appStore.toggleSidebar"
        >
          <i :class="appStore.sidebar.collapsed ? 'el-icon-expand' : 'el-icon-fold'"></i>
        </el-button>
      </div>

      <!-- 导航菜单 -->
      <el-menu
        :default-active="activeMenu"
        :collapse="appStore.sidebar.collapsed"
        :unique-opened="true"
        router
        class="sidebar-menu"
      >
        <el-menu-item index="/dashboard">
          <i class="el-icon-monitor"></i>
          <template #title>企业智能驾驶舱</template>
        </el-menu-item>
        
        <el-menu-item index="/inventory">
          <i class="el-icon-box"></i>
          <template #title>库存管理</template>
        </el-menu-item>

        <el-menu-item index="/finance">
          <i class="el-icon-money"></i>
          <template #title>财务管理</template>
        </el-menu-item>

        <el-menu-item index="/sales">
          <i class="el-icon-shopping-cart"></i>
          <template #title>销售管理</template>
        </el-menu-item>

        <el-menu-item index="/ai-decision">
          <i class="el-icon-cpu"></i>
          <template #title>AI决策</template>
        </el-menu-item>

        <el-menu-item index="/settings">
          <i class="el-icon-setting"></i>
          <template #title>系统设置</template>
        </el-menu-item>
      </el-menu>

      <!-- 底部用户信息 -->
      <div class="sidebar-footer">
        <div class="user-info">
          <el-avatar :size="32" :src="userStore.userInfo?.avatar">
            {{ userStore.userInfo?.username?.charAt(0) || 'U' }}
          </el-avatar>
          <div class="user-details" v-if="!appStore.sidebarCollapsed">
            <div class="username">{{ userStore.userInfo?.username || '用户' }}</div>
            <div class="role">{{ userStore.userInfo?.role || '管理员' }}</div>
          </div>
        </div>
        <el-dropdown @command="handleUserCommand">
          <el-button type="text" class="user-menu-btn">
            <i class="el-icon-more"></i>
          </el-button>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="profile">个人中心</el-dropdown-item>
              <el-dropdown-item command="settings">设置</el-dropdown-item>
              <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
      </div>
    </aside>

    <!-- 主内容区域 -->
    <div class="main-content" :class="{ 'content-collapsed': appStore.sidebar.collapsed }">
      <!-- 顶部导航栏 -->
      <header class="header">
        <div class="header-left">
          <div class="breadcrumb">
            <el-breadcrumb separator="/">
              <el-breadcrumb-item :to="{ path: '/dashboard' }">首页</el-breadcrumb-item>
              <el-breadcrumb-item v-for="item in breadcrumb" :key="item.path">
                {{ item.meta?.title || item.name }}
              </el-breadcrumb-item>
            </el-breadcrumb>
          </div>
        </div>

        <div class="header-right">
          <!-- 主题切换 -->
          <el-tooltip content="切换主题" placement="bottom">
            <el-button
              type="text"
              @click="appStore.toggleTheme"
              class="theme-toggle"
            >
              <i :class="appStore.theme === 'dark' ? 'el-icon-sunny' : 'el-icon-moon'"></i>
            </el-button>
          </el-tooltip>

          <!-- 全屏切换 -->
          <el-tooltip :content="isFullscreen ? '退出全屏' : '全屏'" placement="bottom">
            <el-button
              type="text"
              @click="toggleFullscreen"
              class="fullscreen-toggle"
            >
              <i :class="isFullscreen ? 'el-icon-close' : 'el-icon-full-screen'"></i>
            </el-button>
          </el-tooltip>

          <!-- 消息通知 -->
          <el-tooltip content="消息通知" placement="bottom">
            <el-badge :value="unreadCount" :max="99" class="notification-badge">
              <el-button type="text" @click="showNotifications" class="notification-toggle">
                <i class="el-icon-bell"></i>
              </el-button>
            </el-badge>
          </el-tooltip>

          <!-- 用户菜单 -->
          <el-dropdown @command="handleUserCommand" class="user-dropdown">
            <div class="user-avatar">
              <el-avatar :size="32" :src="userStore.userInfo?.avatar">
                {{ userStore.userInfo?.username?.charAt(0) || 'U' }}
              </el-avatar>
              <span class="username">{{ userStore.userInfo?.username }}</span>
              <i class="el-icon-arrow-down"></i>
            </div>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">
                  <i class="el-icon-user"></i> 个人中心
                </el-dropdown-item>
                <el-dropdown-item command="settings">
                  <i class="el-icon-setting"></i> 设置
                </el-dropdown-item>
                <el-dropdown-item divided command="logout">
                  <i class="el-icon-switch-button"></i> 退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>

      <!-- 页面内容 -->
      <main class="content">
        <slot></slot>
      </main>
    </div>

    <!-- 通知面板 -->
    <NotificationPanel
      v-model:visible="notificationVisible"
      :notifications="notifications"
    />
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, onUnmounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessage, ElMessageBox } from 'element-plus';
import { useAppStore } from '../../stores/app';
import { useUserStore } from '../../stores/user';
import NotificationPanel from '../common/NotificationPanel.vue';

// 路由和状态管理
const route = useRoute();
const router = useRouter();
const appStore = useAppStore();
const userStore = useUserStore();

// 响应式数据
const isFullscreen = ref(false);
const notificationVisible = ref(false);
const unreadCount = ref(3); // 模拟未读消息数
const notifications = ref([
  { id: 1, title: '系统通知', content: '系统将于今晚进行维护', time: '2小时前', read: false },
  { id: 2, title: '库存预警', content: '产品A库存低于安全水平', time: '1天前', read: false },
  { id: 3, title: '财务提醒', content: '本月财务报表已生成', time: '2天前', read: true }
]);

// 计算属性
const activeMenu = computed(() => route.path);

const breadcrumb = computed(() => {
  const matched = route.matched.filter(item => item.meta?.title);
  return matched.slice(1); // 去掉首页
});

// 用户命令处理
const handleUserCommand = async (command: string) => {
  switch (command) {
    case 'profile':
      router.push('/profile');
      break;
    case 'settings':
      router.push('/settings');
      break;
    case 'logout':
      await handleLogout();
      break;
  }
};

// 退出登录
const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    });

    await userStore.logout();
    ElMessage.success('退出登录成功');
    router.push('/login');
  } catch (error) {
    // 用户取消
  }
};

// 全屏切换
const toggleFullscreen = () => {
  if (!document.fullscreenElement) {
    document.documentElement.requestFullscreen().then(() => {
      isFullscreen.value = true;
    });
  } else {
    document.exitFullscreen().then(() => {
      isFullscreen.value = false;
    });
  }
};

// 显示通知
const showNotifications = () => {
  notificationVisible.value = true;
};

// 监听全屏变化
const handleFullscreenChange = () => {
  isFullscreen.value = !!document.fullscreenElement;
};

// 生命周期
onMounted(() => {
  document.addEventListener('fullscreenchange', handleFullscreenChange);
});

onUnmounted(() => {
  document.removeEventListener('fullscreenchange', handleFullscreenChange);
});
</script>

<style scoped lang="scss">
.main-layout {
  height: 100vh;
  display: flex;
  background: #f5f7fa;
}

.sidebar {
  width: 240px;
  background: #001529;
  display: flex;
  flex-direction: column;
  transition: width 0.3s ease;
  
  &.sidebar-collapsed {
    width: 64px;
  }
}

.sidebar-header {
  height: 64px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 16px;
  border-bottom: 1px solid #002140;
  
  .logo {
    display: flex;
    align-items: center;
    color: #fff;
    
    i {
      font-size: 24px;
      color: #1890ff;
      margin-right: 8px;
    }
    
    .logo-text {
      font-size: 18px;
      font-weight: 600;
      white-space: nowrap;
    }
  }
  
  .collapse-btn {
    color: #fff;
    font-size: 16px;
    
    &:hover {
      background: rgba(255, 255, 255, 0.1);
    }
  }
}

.sidebar-menu {
  flex: 1;
  border: none;
  background: transparent;
  
  :deep(.el-menu-item),
  :deep(.el-sub-menu__title) {
    color: #bfbfbf;
    
    i {
      color: #bfbfbf;
    }
    
    &:hover {
      background: rgba(255, 255, 255, 0.1);
      color: #fff;
      
      i {
        color: #fff;
      }
    }
  }
  
  :deep(.el-menu-item.is-active) {
    background: #1890ff;
    color: #fff;
    
    i {
      color: #fff;
    }
  }
}

.sidebar-footer {
  padding: 16px;
  border-top: 1px solid #002140;
  display: flex;
  align-items: center;
  justify-content: space-between;
  
  .user-info {
    display: flex;
    align-items: center;
    
    .user-details {
      margin-left: 12px;
      color: #fff;
      
      .username {
        font-size: 14px;
        font-weight: 500;
      }
      
      .role {
        font-size: 12px;
        color: #8c8c8c;
      }
    }
  }
  
  .user-menu-btn {
    color: #bfbfbf;
    
    &:hover {
      color: #fff;
    }
  }
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  transition: margin-left 0.3s ease;
  
  &.content-collapsed {
    margin-left: -176px;
  }
}

.header {
  height: 64px;
  background: #fff;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  z-index: 100;
  
  .header-left {
    .breadcrumb {
      :deep(.el-breadcrumb) {
        font-size: 14px;
      }
    }
  }
  
  .header-right {
    display: flex;
    align-items: center;
    gap: 16px;
    
    .theme-toggle,
    .fullscreen-toggle,
    .notification-toggle {
      color: #666;
      font-size: 18px;
      
      &:hover {
        color: #1890ff;
      }
    }
    
    .notification-badge {
      :deep(.el-badge__content) {
        top: 8px;
        right: 8px;
      }
    }
    
    .user-dropdown {
      cursor: pointer;
      
      .user-avatar {
        display: flex;
        align-items: center;
        gap: 8px;
        padding: 4px 8px;
        border-radius: 4px;
        
        &:hover {
          background: #f5f5f5;
        }
        
        .username {
          font-size: 14px;
          color: #333;
        }
        
        i {
          color: #999;
          font-size: 12px;
        }
      }
    }
  }
}

.content {
  flex: 1;
  padding: 24px;
  overflow: auto;
  background: #f5f7fa;
}

// 响应式设计
@media (max-width: 768px) {
  .sidebar {
    position: fixed;
    left: -240px;
    z-index: 1000;
    
    &.sidebar-collapsed {
      left: 0;
      width: 240px;
    }
  }
  
  .main-content {
    margin-left: 0 !important;
  }
  
  .header {
    padding: 0 16px;
    
    .header-right {
      .user-dropdown .username {
        display: none;
      }
    }
  }
  
  .content {
    padding: 16px;
  }
}
</style>