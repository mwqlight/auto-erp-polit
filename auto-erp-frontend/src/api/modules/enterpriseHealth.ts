import apiClient from '../index';
import type { EnterpriseHealthResponse } from '../../types/enterprise';

/**
 * 企业健康度API接口
 */
export const enterpriseHealthApi = {
  
  /**
   * 获取企业整体健康度
   */
  getOverallHealth: (include?: string): Promise<EnterpriseHealthResponse> => {
    return apiClient.get('/enterprise-health/overall', {
      params: { include }
    });
  },

  /**
   * 获取财务健康度
   */
  getFinanceHealth: (): Promise<EnterpriseHealthResponse.DomainHealth> => {
    return apiClient.get('/enterprise-health/finance');
  },

  /**
   * 获取运营健康度
   */
  getOperationsHealth: (): Promise<EnterpriseHealthResponse.DomainHealth> => {
    return apiClient.get('/enterprise-health/operations');
  },

  /**
   * 获取销售健康度
   */
  getSalesHealth: (): Promise<EnterpriseHealthResponse.DomainHealth> => {
    return apiClient.get('/enterprise-health/sales');
  },

  /**
   * 获取人力资源健康度
   */
  getHrHealth: (): Promise<EnterpriseHealthResponse.DomainHealth> => {
    return apiClient.get('/enterprise-health/hr');
  },

  /**
   * 获取预警信息
   */
  getAlerts: (): Promise<any[]> => {
    return apiClient.get('/enterprise-health/alerts');
  },

  /**
   * 获取AI洞察
   */
  getAiInsights: (): Promise<any[]> => {
    return apiClient.get('/enterprise-health/ai-insights');
  },

  /**
   * 健康检查
   */
  healthCheck: (): Promise<string> => {
    return apiClient.get('/enterprise-health/health');
  }
};