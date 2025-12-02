<template>
  <div id="app" class="app-container">
    <!-- 路由视图 -->
    <router-view />
    
    <!-- 全局通知组件 -->
    <global-notification />
    
    <!-- 全局加载组件 -->
    <global-loading />
  </div>
</template>

<script setup lang="ts">
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import GlobalNotification from '@/components/global/GlobalNotification.vue'
import GlobalLoading from '@/components/global/GlobalLoading.vue'

const router = useRouter()

onMounted(() => {
  // 应用初始化逻辑
  console.log('企业智能ERP全景驾驶舱已启动')
  
  // 设置全局错误处理
  window.addEventListener('error', (event) => {
    console.error('全局错误:', event.error)
  })
  
  // 设置全局未处理的Promise拒绝处理
  window.addEventListener('unhandledrejection', (event) => {
    console.error('未处理的Promise拒绝:', event.reason)
  })
})
</script>

<style lang="scss" scoped>
.app-container {
  width: 100%;
  height: 100%;
  position: relative;
  background: linear-gradient(135deg, #0d0723 0%, #1a0f4a 50%, #0d0723 100%);
  overflow: hidden;
  
  // 背景粒子效果
  &::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background-image: 
      radial-gradient(circle at 20% 80%, rgba(0, 180, 255, 0.1) 0%, transparent 50%),
      radial-gradient(circle at 80% 20%, rgba(255, 107, 53, 0.1) 0%, transparent 50%),
      radial-gradient(circle at 40% 40%, rgba(0, 255, 157, 0.05) 0%, transparent 50%);
    animation: particleMove 20s infinite linear;
    pointer-events: none;
  }
  
  @keyframes particleMove {
    0% {
      transform: translate(0, 0) rotate(0deg);
    }
    50% {
      transform: translate(10px, 10px) rotate(180deg);
    }
    100% {
      transform: translate(0, 0) rotate(360deg);
    }
  }
}
</style>