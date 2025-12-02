<template>
  <el-drawer
    v-model="visible"
    title="消息通知"
    direction="rtl"
    size="400px"
    class="notification-panel"
  >
    <!-- 通知头部 -->
    <div class="notification-header">
      <div class="header-actions">
        <el-button type="text" @click="markAllAsRead" :disabled="unreadCount === 0">
          全部已读
        </el-button>
        <el-button type="text" @click="clearAll" :disabled="notifications.length === 0">
          清空
        </el-button>
      </div>
      <div class="header-stats">
        <span class="unread-count">未读: {{ unreadCount }}</span>
        <span class="total-count">总计: {{ notifications.length }}</span>
      </div>
    </div>

    <!-- 通知列表 -->
    <div class="notification-list">
      <div
        v-for="notification in notifications"
        :key="notification.id"
        class="notification-item"
        :class="{ unread: !notification.read }"
        @click="handleNotificationClick(notification)"
      >
        <div class="notification-icon">
          <el-badge is-dot :hidden="notification.read">
            <i :class="getNotificationIcon(notification)"></i>
          </el-badge>
        </div>
        
        <div class="notification-content">
          <div class="notification-title">
            {{ notification.title }}
          </div>
          <div class="notification-message">
            {{ notification.content }}
          </div>
          <div class="notification-time">
            {{ formatTime(notification.time) }}
          </div>
        </div>
        
        <div class="notification-actions">
          <el-button
            type="text"
            size="small"
            @click.stop="markAsRead(notification)"
            v-if="!notification.read"
          >
            标记已读
          </el-button>
          <el-button
            type="text"
            size="small"
            @click.stop="deleteNotification(notification)"
          >
            删除
          </el-button>
        </div>
      </div>

      <!-- 空状态 -->
      <div v-if="notifications.length === 0" class="empty-state">
        <i class="el-icon-bell" style="font-size: 48px; color: #ccc;"></i>
        <p>暂无通知</p>
      </div>
    </div>

    <!-- 通知设置 -->
    <div class="notification-settings">
      <el-divider content-position="left">通知设置</el-divider>
      <div class="setting-item">
        <span>声音提醒</span>
        <el-switch v-model="soundEnabled" />
      </div>
      <div class="setting-item">
        <span>桌面通知</span>
        <el-switch v-model="desktopNotifications" />
      </div>
      <div class="setting-item">
        <span>邮件通知</span>
        <el-switch v-model="emailNotifications" />
      </div>
    </div>
  </el-drawer>
</template>

<script setup lang="ts">
import { ref, computed, watch } from 'vue';
import { ElMessage } from 'element-plus';

// 通知接口定义
interface Notification {
  id: number;
  title: string;
  content: string;
  time: string;
  read: boolean;
  type?: 'system' | 'warning' | 'info' | 'success' | 'error';
  action?: string;
  priority?: 'low' | 'medium' | 'high' | 'urgent';
}

// Props
interface Props {
  visible: boolean;
  notifications: Notification[];
}

const props = withDefaults(defineProps<Props>(), {
  visible: false,
  notifications: () => []
});

// Emits
const emit = defineEmits<{
  'update:visible': [value: boolean];
  'notification-click': [notification: Notification];
  'mark-as-read': [notification: Notification];
  'mark-all-read': [];
  'delete-notification': [notification: Notification];
  'clear-all': [];
}>();

// 响应式数据
const soundEnabled = ref(true);
const desktopNotifications = ref(false);
const emailNotifications = ref(false);

// 计算属性
const unreadCount = computed(() => {
  return props.notifications.filter(n => !n.read).length;
});

// 通知图标映射
const getNotificationIcon = (notification: Notification) => {
  const iconMap = {
    system: 'el-icon-s-promotion',
    warning: 'el-icon-warning',
    info: 'el-icon-info',
    success: 'el-icon-success',
    error: 'el-icon-error'
  };
  
  return iconMap[notification.type || 'info'];
};

// 格式化时间
const formatTime = (time: string) => {
  const now = new Date();
  const target = new Date(time);
  const diffInSeconds = Math.floor((now.getTime() - target.getTime()) / 1000);

  if (diffInSeconds < 60) {
    return '刚刚';
  } else if (diffInSeconds < 3600) {
    return `${Math.floor(diffInSeconds / 60)}分钟前`;
  } else if (diffInSeconds < 86400) {
    return `${Math.floor(diffInSeconds / 3600)}小时前`;
  } else if (diffInSeconds < 2592000) {
    return `${Math.floor(diffInSeconds / 86400)}天前`;
  } else {
    return target.toLocaleDateString('zh-CN');
  }
};

// 处理通知点击
const handleNotificationClick = (notification: Notification) => {
  // 标记为已读
  if (!notification.read) {
    markAsRead(notification);
  }
  
  // 触发点击事件
  emit('notification-click', notification);
  
  // 根据action处理不同操作
  if (notification.action) {
    handleNotificationAction(notification);
  }
};

// 处理通知操作
const handleNotificationAction = (notification: Notification) => {
  // 这里可以根据不同的action执行不同的操作
  // 例如：跳转到特定页面、打开弹窗等
  console.log('处理通知操作:', notification.action);
};

// 标记为已读
const markAsRead = (notification: Notification) => {
  emit('mark-as-read', notification);
  ElMessage.success('标记为已读');
};

// 标记全部为已读
const markAllAsRead = () => {
  emit('mark-all-read');
  ElMessage.success('全部标记为已读');
};

// 删除通知
deleteNotification = (notification: Notification) => {
  emit('delete-notification', notification);
  ElMessage.success('删除成功');
};

// 清空所有通知
const clearAll = () => {
  emit('clear-all');
  ElMessage.success('清空成功');
};

// 监听visible变化
watch(() => props.visible, (newVal) => {
  if (newVal) {
    // 面板打开时的逻辑
    console.log('通知面板已打开');
  }
});

// 关闭面板
const closePanel = () => {
  emit('update:visible', false);
};
</script>

<style scoped lang="scss">
.notification-panel {
  :deep(.el-drawer) {
    .el-drawer__header {
      margin-bottom: 0;
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;
    }
    
    .el-drawer__body {
      padding: 0;
      display: flex;
      flex-direction: column;
    }
  }
}

.notification-header {
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  
  .header-actions {
    .el-button {
      padding: 4px 8px;
      font-size: 12px;
    }
  }
  
  .header-stats {
    font-size: 12px;
    color: #666;
    
    .unread-count {
      color: #ff4d4f;
      margin-right: 8px;
    }
    
    .total-count {
      color: #999;
    }
  }
}

.notification-list {
  flex: 1;
  overflow-y: auto;
  
  .notification-item {
    display: flex;
    padding: 16px 20px;
    border-bottom: 1px solid #f5f5f5;
    cursor: pointer;
    transition: background-color 0.3s ease;
    
    &:hover {
      background-color: #f9f9f9;
    }
    
    &.unread {
      background-color: #f0f9ff;
      
      &:hover {
        background-color: #e6f7ff;
      }
    }
    
    .notification-icon {
      margin-right: 12px;
      display: flex;
      align-items: flex-start;
      
      i {
        font-size: 18px;
        color: #1890ff;
      }
      
      :deep(.el-badge) {
        .el-badge__content {
          background-color: #ff4d4f;
        }
      }
    }
    
    .notification-content {
      flex: 1;
      min-width: 0;
      
      .notification-title {
        font-size: 14px;
        font-weight: 500;
        color: #333;
        margin-bottom: 4px;
        line-height: 1.4;
      }
      
      .notification-message {
        font-size: 12px;
        color: #666;
        line-height: 1.4;
        margin-bottom: 4px;
        overflow: hidden;
        text-overflow: ellipsis;
        display: -webkit-box;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
      }
      
      .notification-time {
        font-size: 11px;
        color: #999;
      }
    }
    
    .notification-actions {
      display: flex;
      flex-direction: column;
      gap: 4px;
      margin-left: 8px;
      
      .el-button {
        padding: 2px 4px;
        font-size: 11px;
        height: auto;
        
        &:hover {
          background-color: rgba(24, 144, 255, 0.1);
        }
      }
    }
  }
  
  .empty-state {
    text-align: center;
    padding: 60px 20px;
    color: #999;
    
    p {
      margin-top: 16px;
      font-size: 14px;
    }
  }
}

.notification-settings {
  padding: 20px;
  border-top: 1px solid #f0f0f0;
  
  .el-divider {
    margin: 0 0 16px 0;
    
    :deep(.el-divider__text) {
      font-size: 12px;
      color: #666;
    }
  }
  
  .setting-item {
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 12px;
    font-size: 14px;
    color: #333;
    
    &:last-child {
      margin-bottom: 0;
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .notification-panel {
    :deep(.el-drawer) {
      width: 100% !important;
    }
  }
  
  .notification-item {
    padding: 12px 16px !important;
    
    .notification-actions {
      display: none !important;
    }
  }
}
</style>