<template>
  <div class="login-container">
    <!-- 背景粒子效果 -->
    <div class="particles-background"></div>
    
    <!-- 登录卡片 -->
    <div class="login-card">
      <!-- 头部 -->
      <div class="login-header">
        <div class="logo">
          <i class="el-icon-data-analysis"></i>
          <span class="logo-text">企业智能驾驶舱</span>
        </div>
        <div class="welcome-text">
          <h1>欢迎回来</h1>
          <p>请登录您的账户</p>
        </div>
      </div>

      <!-- 登录表单 -->
      <div class="login-form">
        <el-form
          ref="loginFormRef"
          :model="loginForm"
          :rules="loginRules"
          label-width="0"
          size="large"
        >
          <el-form-item prop="username">
            <el-input
              v-model="loginForm.username"
              placeholder="请输入用户名"
              prefix-icon="User"
              clearable
            />
          </el-form-item>
          
          <el-form-item prop="password">
            <el-input
              v-model="loginForm.password"
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              show-password
              clearable
              @keyup.enter="handleLogin"
            />
          </el-form-item>
          
          <el-form-item>
            <el-button
              type="primary"
              size="large"
              :loading="loading"
              @click="handleLogin"
              class="login-button"
            >
              {{ loading ? '登录中...' : '登录' }}
            </el-button>
          </el-form-item>
        </el-form>

        <!-- 快速登录提示 -->
        <div class="quick-login-tip">
          <p>演示账号：admin / admin123</p>
        </div>
      </div>

      <!-- 底部信息 -->
      <div class="login-footer">
        <p>© 2024 企业智能ERP全景驾驶舱系统</p>
      </div>
    </div>

    <!-- 系统信息面板 -->
    <div class="system-info">
      <div class="info-card">
        <h3>系统特性</h3>
        <ul>
          <li><i class="el-icon-monitor"></i> 3D可视化企业全景</li>
          <li><i class="el-icon-data-analysis"></i> AI智能决策支持</li>
          <li><i class="el-icon-warning"></i> 实时风险预警</li>
          <li><i class="el-icon-trend-charts"></i> 多维度数据分析</li>
        </ul>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { useUserStore } from '../stores/user';
import type { FormInstance, FormRules } from 'element-plus';

// 路由和状态管理
const router = useRouter();
const userStore = useUserStore();

// 表单引用
const loginFormRef = ref<FormInstance>();

// 表单数据
const loginForm = reactive({
  username: '',
  password: ''
});

// 加载状态
const loading = ref(false);

// 表单验证规则
const loginRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度在 3 到 20 个字符', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
  ]
};

/**
 * 处理登录
 */
const handleLogin = async () => {
  if (!loginFormRef.value) return;

  try {
    // 表单验证
    const valid = await loginFormRef.value.validate();
    if (!valid) return;

    loading.value = true;

    // 调用登录API
    await userStore.login({
      username: loginForm.username,
      password: loginForm.password
    });

    // 登录成功
    ElMessage.success('登录成功！');
    
    // 跳转到首页
    router.push('/dashboard');
    
  } catch (error: any) {
    console.error('登录失败:', error);
    ElMessage.error(error.message || '登录失败，请检查用户名和密码');
  } finally {
    loading.value = false;
  }
};

/**
 * 快速登录（演示用）
 */
const quickLogin = () => {
  loginForm.username = 'admin';
  loginForm.password = 'admin123';
  handleLogin();
};

// 自动填充演示账号（开发环境）
if (import.meta.env.DEV) {
  loginForm.username = 'admin';
  loginForm.password = 'admin123';
}
</script>

<style scoped lang="scss">
.login-container {
  height: 100vh;
  width: 100vw;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #0d0723 0%, #1a0f4a 50%, #0d0723 100%);
  position: relative;
  overflow: hidden;
}

.particles-background {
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

.login-card {
  width: 400px;
  background: rgba(255, 255, 255, 0.95);
  border-radius: 16px;
  padding: 40px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
  backdrop-filter: blur(10px);
  border: 1px solid rgba(255, 255, 255, 0.2);
  z-index: 10;
}

.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.logo {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
  
  i {
    font-size: 32px;
    color: #1890ff;
    margin-right: 12px;
  }
  
  .logo-text {
    font-size: 24px;
    font-weight: 600;
    color: #1890ff;
  }
}

.welcome-text {
  h1 {
    font-size: 28px;
    font-weight: 600;
    color: #333;
    margin-bottom: 8px;
  }
  
  p {
    font-size: 14px;
    color: #666;
  }
}

.login-form {
  .el-form-item {
    margin-bottom: 24px;
  }
  
  .login-button {
    width: 100%;
    height: 48px;
    font-size: 16px;
    border-radius: 8px;
    background: linear-gradient(135deg, #1890ff 0%, #36cfc9 100%);
    border: none;
    
    &:hover {
      background: linear-gradient(135deg, #40a9ff 0%, #5cdbd3 100%);
    }
  }
}

.quick-login-tip {
  margin-top: 20px;
  padding: 12px;
  background: #f0f9ff;
  border-radius: 6px;
  border: 1px solid #91d5ff;
  
  p {
    font-size: 12px;
    color: #1890ff;
    text-align: center;
    margin: 0;
  }
}

.login-footer {
  margin-top: 30px;
  text-align: center;
  
  p {
    font-size: 12px;
    color: #999;
  }
}

.system-info {
  position: absolute;
  right: 5%;
  top: 50%;
  transform: translateY(-50%);
  
  .info-card {
    background: rgba(255, 255, 255, 0.95);
    border-radius: 16px;
    padding: 30px;
    box-shadow: 0 20px 40px rgba(0, 0, 0, 0.3);
    backdrop-filter: blur(10px);
    border: 1px solid rgba(255, 255, 255, 0.2);
    min-width: 300px;
    
    h3 {
      font-size: 20px;
      font-weight: 600;
      color: #333;
      margin-bottom: 20px;
      text-align: center;
    }
    
    ul {
      list-style: none;
      padding: 0;
      margin: 0;
      
      li {
        display: flex;
        align-items: center;
        margin-bottom: 12px;
        font-size: 14px;
        color: #666;
        
        i {
          color: #1890ff;
          margin-right: 10px;
          font-size: 16px;
        }
        
        &:last-child {
          margin-bottom: 0;
        }
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .login-container {
    padding: 20px;
  }
  
  .login-card {
    width: 100%;
    max-width: 400px;
    padding: 30px 20px;
  }
  
  .system-info {
    display: none;
  }
}
</style>