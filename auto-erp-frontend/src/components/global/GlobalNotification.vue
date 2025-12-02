<template>
  <div class="global-notification">
    <!-- 全局通知容器 -->
    <div class="notification-container">
      <transition-group name="notification" tag="div">
        <div 
          v-for="notification in notifications" 
          :key="notification.id"
          class="notification-item"
          :class="notification.type"
        >
          <div class="notification-icon">
            <i :class="getNotificationIcon(notification.type)"></i>
          </div>
          <div class="notification-content">
            <div class="notification-title">{{ notification.title }}</div>
            <div class="notification-message">{{ notification.message }}</div>
            <div class="notification-time">{{ formatTime(notification.timestamp) }}</div>
          </div>
          <div class="notification-actions">
            <el-button 
              type="text" 
              size="small" 
              @click="closeNotification(notification.id)"
              class="close-btn"
            >
              <i class="el-icon-close"></i>
            </el-button>
          </div>
        </div>
      </transition-group>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'

interface Notification {
  id: string
  type: 'success' | 'warning' | 'error' | 'info'
  title: string
  message: string
  timestamp: number
  duration?: number
}

// 响应式数据
const notifications = ref<Notification[]>([])

// 获取通知图标
const getNotificationIcon = (type: string) => {
  const icons = {
    success: 'el-icon-success',
    warning: 'el-icon-warning',
    error: 'el-icon-error',
    info: 'el-icon-info'
  }
  return icons[type as keyof typeof icons] || 'el-icon-info'
}

// 格式化时间
const formatTime = (timestamp: number) => {
  const now = Date.now()
  const diff = now - timestamp
  
  if (diff < 60000) {
    return '刚刚'
  } else if (diff < 3600000) {
    return `${Math.floor(diff / 60000)}分钟前`
  } else if (diff < 86400000) {
    return `${Math.floor(diff / 3600000)}小时前`
  } else {
    return `${Math.floor(diff / 86400000)}天前`
  }
}

// 添加通知
const addNotification = (notification: Omit<Notification, 'id' | 'timestamp'>) => {
  const newNotification: Notification = {
    ...notification,
    id: `notification_${Date.now()}_${Math.random().toString(36).substr(2, 9)}`,
    timestamp: Date.now()
  }
  
  notifications.value.unshift(newNotification)
  
  // 自动关闭
  if (newNotification.duration !== 0) {
    setTimeout(() => {
      closeNotification(newNotification.id)
    }, newNotification.duration || 5000)
  }
}

// 关闭通知
const closeNotification = (id: string) => {
  const index = notifications.value.findIndex(n => n.id === id)
  if (index > -1) {
    notifications.value.splice(index, 1)
  }
}

// 清空所有通知
const clearAllNotifications = () => {
  notifications.value = []
}

// 全局事件监听
const handleGlobalNotification = (event: CustomEvent) => {
  const { type, title, message, duration } = event.detail
  addNotification({ type, title, message, duration })
}

// 生命周期
onMounted(() => {
  // 监听全局通知事件
  window.addEventListener('global-notification', handleGlobalNotification as EventListener)
  
  // 暴露方法到全局
  ;(window as any).$notification = {
    add: addNotification,
    close: closeNotification,
    clear: clearAllNotifications
  }
})

onUnmounted(() => {
  window.removeEventListener('global-notification', handleGlobalNotification as EventListener)
})

// 导出方法供其他组件使用
defineExpose({
  addNotification,
  closeNotification,
  clearAllNotifications
})
</script>

<style scoped lang="scss">
.global-notification {
  position: fixed;
  top: 80px;
  right: 20px;
  z-index: 9999;
  pointer-events: none;
}

.notification-container {
  display: flex;
  flex-direction: column;
  gap: 12px;
  max-width: 400px;
  pointer-events: auto;
}

.notification-item {
  display: flex;
  align-items: flex-start;
  padding: 16px;
  border-radius: 8px;
  background: #fff;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  border-left: 4px solid #ccc;
  animation: slideInRight 0.3s ease;
  
  &.success {
    border-left-color: #67c23a;
    .notification-icon i {
      color: #67c23a;
    }
  }
  
  &.warning {
    border-left-color: #e6a23c;
    .notification-icon i {
      color: #e6a23c;
    }
  }
  
  &.error {
    border-left-color: #f56c6c;
    .notification-icon i {
      color: #f56c6c;
    }
  }
  
  &.info {
    border-left-color: #909399;
    .notification-icon i {
      color: #909399;
    }
  }
}

.notification-icon {
  margin-right: 12px;
  
  i {
    font-size: 20px;
  }
}

.notification-content {
  flex: 1;
  min-width: 0;
}

.notification-title {
  font-size: 14px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 4px;
}

.notification-message {
  font-size: 13px;
  color: #606266;
  line-height: 1.4;
  margin-bottom: 4px;
}

.notification-time {
  font-size: 12px;
  color: #909399;
}

.notification-actions {
  margin-left: 12px;
  
  .close-btn {
    color: #c0c4cc;
    
    &:hover {
      color: #909399;
    }
  }
}

// 动画效果
.notification-enter-active,
.notification-leave-active {
  transition: all 0.3s ease;
}

.notification-enter-from {
  opacity: 0;
  transform: translateX(100%);
}

.notification-leave-to {
  opacity: 0;
  transform: translateX(100%);
}

.notification-move {
  transition: transform 0.3s ease;
}

@keyframes slideInRight {
  from {
    opacity: 0;
    transform: translateX(100%);
  }
  to {
    opacity: 1;
    transform: translateX(0);
  }
}

// 响应式设计
@media (max-width: 768px) {
  .global-notification {
    top: 60px;
    right: 10px;
    left: 10px;
  }
  
  .notification-container {
    max-width: none;
  }
  
  .notification-item {
    padding: 12px;
  }
}
</style>