import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export interface AppState {
  theme: 'light' | 'dark'
  sidebar: {
    collapsed: boolean
    width: number
    collapsedWidth: number
  }
  loading: boolean
  globalLoading: boolean
  pageTitle: string
}

export const useAppStore = defineStore('app', () => {
  // 状态
  const theme = ref<AppState['theme']>('dark')
  const sidebar = ref<AppState['sidebar']>({
    collapsed: false,
    width: 280,
    collapsedWidth: 80
  })
  const loading = ref<AppState['loading']>(false)
  const globalLoading = ref<AppState['globalLoading']>(false)
  const pageTitle = ref<AppState['pageTitle']>('企业智能ERP全景驾驶舱')

  // 计算属性
  const isDark = computed(() => theme.value === 'dark')
  const isLight = computed(() => theme.value === 'light')
  const sidebarWidth = computed(() => 
    sidebar.value.collapsed ? sidebar.value.collapsedWidth : sidebar.value.width
  )

  // Actions
  const toggleTheme = () => {
    theme.value = theme.value === 'dark' ? 'light' : 'dark'
  }

  const toggleSidebar = () => {
    sidebar.value.collapsed = !sidebar.value.collapsed
  }

  const setLoading = (value: boolean) => {
    loading.value = value
  }

  const setGlobalLoading = (value: boolean) => {
    globalLoading.value = value
  }

  const setPageTitle = (title: string) => {
    pageTitle.value = title
  }

  return {
    // State
    theme,
    sidebar,
    loading,
    globalLoading,
    pageTitle,
    
    // Computed
    isDark,
    isLight,
    sidebarWidth,
    
    // Actions
    toggleTheme,
    toggleSidebar,
    setLoading,
    setGlobalLoading,
    setPageTitle
  }
})