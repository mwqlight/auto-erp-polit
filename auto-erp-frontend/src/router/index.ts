import { createRouter, createWebHistory } from 'vue-router'
import type { RouteRecordRaw } from 'vue-router'

// 路由配置
const routes: RouteRecordRaw[] = [
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/LoginPage.vue'),
    meta: {
      title: '登录',
      requiresAuth: false
    }
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: () => import('@/views/Dashboard.vue'),
    meta: {
      title: '企业智能驾驶舱',
      requiresAuth: true
    }
  },
  {
    path: '/inventory',
    name: 'Inventory',
    component: () => import('@/views/InventoryManagement.vue'),
    meta: {
      title: '库存管理',
      requiresAuth: true
    }
  },
  {
    path: '/finance',
    name: 'Finance',
    component: () => import('@/views/FinancialManagement.vue'),
    meta: {
      title: '财务管理',
      requiresAuth: true
    }
  },
  {
    path: '/sales',
    name: 'Sales',
    component: () => import('@/views/SalesManagement.vue'),
    meta: {
      title: '销售管理',
      requiresAuth: true
    }
  },
  {
    path: '/organization',
    name: 'Organization',
    component: () => import('@/views/OrganizationManagement.vue'),
    meta: {
      title: '组织架构管理',
      requiresAuth: true
    }
  },
  {
    path: '/employee',
    name: 'Employee',
    component: () => import('@/views/EmployeeManagement.vue'),
    meta: {
      title: '员工管理',
      requiresAuth: true
    }
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/NotFound.vue'),
    meta: {
      title: '页面未找到',
      requiresAuth: false
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  }
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = `${to.meta.title} - 企业智能ERP全景驾驶舱`
  }
  
  // 检查是否需要认证
  const token = localStorage.getItem('token')
  if (to.meta.requiresAuth && !token) {
    next('/login')
  } else if (to.path === '/login' && token) {
    next('/dashboard')
  } else {
    next()
  }
})

router.afterEach((to) => {
  // 路由切换后滚动到顶部
  window.scrollTo(0, 0)
})

export default router