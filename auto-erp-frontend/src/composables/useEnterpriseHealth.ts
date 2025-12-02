import { ref, computed } from 'vue';
import { enterpriseHealthApi } from '../api/modules/enterpriseHealth';
import type { EnterpriseHealthResponse, HealthStatus } from '../types/enterprise';

/**
 * 企业健康度组合式API
 */
export function useEnterpriseHealth() {
  // 响应式数据
  const healthData = ref<EnterpriseHealthResponse | null>(null);
  const loading = ref(false);
  const error = ref<string | null>(null);

  // 计算属性
  const overallScore = computed(() => healthData.value?.overallHealthScore || 0);
  const overallStatus = computed(() => healthData.value?.status || HealthStatus.CRITICAL);
  const domains = computed(() => healthData.value?.domains || {});
  const alerts = computed(() => healthData.value?.alerts || []);
  const aiInsights = computed(() => healthData.value?.aiInsights || []);

  // 状态颜色映射
  const statusColors = {
    [HealthStatus.HEALTHY]: '#52c41a',
    [HealthStatus.AT_RISK]: '#faad14',
    [HealthStatus.CRITICAL]: '#ff4d4f'
  };

  // 状态文本映射
  const statusTexts = {
    [HealthStatus.HEALTHY]: '健康',
    [HealthStatus.AT_RISK]: '有风险',
    [HealthStatus.CRITICAL]: '严重'
  };

  /**
   * 获取企业健康度数据
   */
  const fetchHealthData = async (include?: string) => {
    loading.value = true;
    error.value = null;
    
    try {
      healthData.value = await enterpriseHealthApi.getOverallHealth(include);
    } catch (err) {
      error.value = err instanceof Error ? err.message : '获取健康度数据失败';
      console.error('获取企业健康度数据失败:', err);
    } finally {
      loading.value = false;
    }
  };

  /**
   * 获取特定业务域健康度
   */
  const fetchDomainHealth = async (domain: string) => {
    try {
      switch (domain) {
        case 'finance':
          return await enterpriseHealthApi.getFinanceHealth();
        case 'operations':
          return await enterpriseHealthApi.getOperationsHealth();
        case 'sales':
          return await enterpriseHealthApi.getSalesHealth();
        case 'hr':
          return await enterpriseHealthApi.getHrHealth();
        default:
          throw new Error(`未知的业务域: ${domain}`);
      }
    } catch (err) {
      console.error(`获取${domain}健康度失败:`, err);
      throw err;
    }
  };

  /**
   * 获取预警信息
   */
  const fetchAlerts = async () => {
    try {
      return await enterpriseHealthApi.getAlerts();
    } catch (err) {
      console.error('获取预警信息失败:', err);
      throw err;
    }
  };

  /**
   * 获取AI洞察
   */
  const fetchAiInsights = async () => {
    try {
      return await enterpriseHealthApi.getAiInsights();
    } catch (err) {
      console.error('获取AI洞察失败:', err);
      throw err;
    }
  };

  /**
   * 健康检查
   */
  const healthCheck = async () => {
    try {
      return await enterpriseHealthApi.healthCheck();
    } catch (err) {
      console.error('健康检查失败:', err);
      throw err;
    }
  };

  /**
   * 重置数据
   */
  const reset = () => {
    healthData.value = null;
    loading.value = false;
    error.value = null;
  };

  return {
    // 响应式数据
    healthData,
    loading,
    error,
    
    // 计算属性
    overallScore,
    overallStatus,
    domains,
    alerts,
    aiInsights,
    
    // 状态映射
    statusColors,
    statusTexts,
    
    // 方法
    fetchHealthData,
    fetchDomainHealth,
    fetchAlerts,
    fetchAiInsights,
    healthCheck,
    reset
  };
}