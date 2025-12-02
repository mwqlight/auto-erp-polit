import apiClient from '../index';
import type { InventoryOptimizationRequest, InventoryOptimizationResponse } from '../../types/inventory';

/**
 * AI库存优化API接口
 */
export const inventoryOptimizationApi = {
  
  /**
   * 执行AI库存优化分析
   */
  optimizeInventory: (request: InventoryOptimizationRequest): Promise<InventoryOptimizationResponse> => {
    return apiClient.post('/ai-inventory/optimize', request);
  },

  /**
   * 获取产品需求预测
   */
  getDemandForecast: (sku: string, days: number = 30): Promise<any> => {
    return apiClient.get(`/ai-inventory/demand-forecast/${sku}`, {
      params: { days }
    });
  },

  /**
   * 计算安全库存水平
   */
  calculateSafetyStock: (sku: string, serviceLevel: number = 95.0): Promise<any> => {
    return apiClient.get(`/ai-inventory/safety-stock/${sku}`, {
      params: { serviceLevel }
    });
  },

  /**
   * 计算经济订货批量
   */
  calculateEconomicOrderQuantity: (
    sku: string, 
    demand: number, 
    orderingCost: number, 
    holdingCost: number
  ): Promise<any> => {
    return apiClient.get(`/ai-inventory/eoq/${sku}`, {
      params: { demand, orderingCost, holdingCost }
    });
  },

  /**
   * 生成库存优化报告
   */
  generateOptimizationReport: (optimizationId: string): Promise<any> => {
    return apiClient.get(`/ai-inventory/report/${optimizationId}`);
  },

  /**
   * 模拟库存优化效果
   */
  simulateOptimizationEffect: (
    request: InventoryOptimizationRequest, 
    simulationPeriod: number = 90
  ): Promise<any> => {
    return apiClient.post('/ai-inventory/simulate', request, {
      params: { simulationPeriod }
    });
  },

  /**
   * 批量获取产品需求预测
   */
  batchDemandForecast: (skus: string[], days: number = 30): Promise<any> => {
    return apiClient.post('/ai-inventory/batch-demand-forecast', skus, {
      params: { days }
    });
  },

  /**
   * 健康检查
   */
  healthCheck: (): Promise<string> => {
    return apiClient.get('/ai-inventory/health');
  }
};