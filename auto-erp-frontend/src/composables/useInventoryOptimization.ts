import { ref, computed } from 'vue';
import { inventoryOptimizationApi } from '../api/modules/inventoryOptimization';
import type { 
  InventoryOptimizationRequest, 
  InventoryOptimizationResponse,
  OptimizationStatus,
  OptimizationType,
  RiskLevel,
  InsightType,
  ImplementationPriority
} from '../types/inventory';

/**
 * AI库存优化组合式API
 */
export function useInventoryOptimization() {
  // 响应式数据
  const optimizationResult = ref<InventoryOptimizationResponse | null>(null);
  const loading = ref(false);
  const error = ref<string | null>(null);

  // 计算属性
  const overallOptimization = computed(() => optimizationResult.value?.overallOptimization || null);
  const productOptimizations = computed(() => optimizationResult.value?.productOptimizations || []);
  const costBenefitAnalysis = computed(() => optimizationResult.value?.costBenefitAnalysis || null);
  const riskAnalysis = computed(() => optimizationResult.value?.riskAnalysis || null);
  const aiInsights = computed(() => optimizationResult.value?.aiInsights || []);

  // 状态颜色映射
  const statusColors = {
    [OptimizationStatus.SUCCESS]: '#52c41a',
    [OptimizationStatus.PARTIAL_SUCCESS]: '#faad14',
    [OptimizationStatus.FAILED]: '#ff4d4f'
  };

  const optimizationTypeColors = {
    [OptimizationType.INCREASE]: '#52c41a',
    [OptimizationType.DECREASE]: '#ff4d4f',
    [OptimizationType.MAINTAIN]: '#1890ff'
  };

  const riskLevelColors = {
    [RiskLevel.LOW]: '#52c41a',
    [RiskLevel.MEDIUM]: '#faad14',
    [RiskLevel.HIGH]: '#ff7a45',
    [RiskLevel.CRITICAL]: '#ff4d4f'
  };

  const insightTypeColors = {
    [InsightType.OPPORTUNITY]: '#52c41a',
    [InsightType.RISK]: '#ff4d4f',
    [InsightType.RECOMMENDATION]: '#1890ff'
  };

  // 状态文本映射
  const statusTexts = {
    [OptimizationStatus.SUCCESS]: '成功',
    [OptimizationStatus.PARTIAL_SUCCESS]: '部分成功',
    [OptimizationStatus.FAILED]: '失败'
  };

  const optimizationTypeTexts = {
    [OptimizationType.INCREASE]: '增加库存',
    [OptimizationType.DECREASE]: '减少库存',
    [OptimizationType.MAINTAIN]: '维持现状'
  };

  const riskLevelTexts = {
    [RiskLevel.LOW]: '低风险',
    [RiskLevel.MEDIUM]: '中风险',
    [RiskLevel.HIGH]: '高风险',
    [RiskLevel.CRITICAL]: '严重风险'
  };

  const insightTypeTexts = {
    [InsightType.OPPORTUNITY]: '机会',
    [InsightType.RISK]: '风险',
    [InsightType.RECOMMENDATION]: '建议'
  };

  const priorityTexts = {
    [ImplementationPriority.LOW]: '低优先级',
    [ImplementationPriority.MEDIUM]: '中优先级',
    [ImplementationPriority.HIGH]: '高优先级',
    [ImplementationPriority.CRITICAL]: '紧急优先级'
  };

  /**
   * 执行库存优化分析
   */
  const optimizeInventory = async (request: InventoryOptimizationRequest) => {
    loading.value = true;
    error.value = null;
    
    try {
      optimizationResult.value = await inventoryOptimizationApi.optimizeInventory(request);
    } catch (err) {
      error.value = err instanceof Error ? err.message : '库存优化分析失败';
      console.error('库存优化分析失败:', err);
    } finally {
      loading.value = false;
    }
  };

  /**
   * 获取产品需求预测
   */
  const getDemandForecast = async (sku: string, days: number = 30) => {
    try {
      return await inventoryOptimizationApi.getDemandForecast(sku, days);
    } catch (err) {
      console.error('获取需求预测失败:', err);
      throw err;
    }
  };

  /**
   * 计算安全库存
   */
  const calculateSafetyStock = async (sku: string, serviceLevel: number = 95.0) => {
    try {
      return await inventoryOptimizationApi.calculateSafetyStock(sku, serviceLevel);
    } catch (err) {
      console.error('计算安全库存失败:', err);
      throw err;
    }
  };

  /**
   * 计算经济订货批量
   */
  const calculateEOQ = async (sku: string, demand: number, orderingCost: number, holdingCost: number) => {
    try {
      return await inventoryOptimizationApi.calculateEconomicOrderQuantity(sku, demand, orderingCost, holdingCost);
    } catch (err) {
      console.error('计算经济订货批量失败:', err);
      throw err;
    }
  };

  /**
   * 生成优化报告
   */
  const generateReport = async (optimizationId: string) => {
    try {
      return await inventoryOptimizationApi.generateOptimizationReport(optimizationId);
    } catch (err) {
      console.error('生成优化报告失败:', err);
      throw err;
    }
  };

  /**
   * 模拟优化效果
   */
  const simulateEffect = async (request: InventoryOptimizationRequest, simulationPeriod: number = 90) => {
    try {
      return await inventoryOptimizationApi.simulateOptimizationEffect(request, simulationPeriod);
    } catch (err) {
      console.error('模拟优化效果失败:', err);
      throw err;
    }
  };

  /**
   * 批量获取需求预测
   */
  const batchDemandForecast = async (skus: string[], days: number = 30) => {
    try {
      return await inventoryOptimizationApi.batchDemandForecast(skus, days);
    } catch (err) {
      console.error('批量获取需求预测失败:', err);
      throw err;
    }
  };

  /**
   * 健康检查
   */
  const healthCheck = async () => {
    try {
      return await inventoryOptimizationApi.healthCheck();
    } catch (err) {
      console.error('健康检查失败:', err);
      throw err;
    }
  };

  /**
   * 重置数据
   */
  const reset = () => {
    optimizationResult.value = null;
    loading.value = false;
    error.value = null;
  };

  return {
    // 响应式数据
    optimizationResult,
    loading,
    error,
    
    // 计算属性
    overallOptimization,
    productOptimizations,
    costBenefitAnalysis,
    riskAnalysis,
    aiInsights,
    
    // 状态映射
    statusColors,
    optimizationTypeColors,
    riskLevelColors,
    insightTypeColors,
    
    statusTexts,
    optimizationTypeTexts,
    riskLevelTexts,
    insightTypeTexts,
    priorityTexts,
    
    // 方法
    optimizeInventory,
    getDemandForecast,
    calculateSafetyStock,
    calculateEOQ,
    generateReport,
    simulateEffect,
    batchDemandForecast,
    healthCheck,
    reset
  };
}