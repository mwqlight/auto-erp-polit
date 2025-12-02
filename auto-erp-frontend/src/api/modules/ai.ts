import request from '@/utils/request'

/**
 * AI决策接口类型定义
 */
export interface AIDecisionResponse {
  type: string
  confidence: number
  recommendations: string[]
  impactLevel: string
  implementationTime: string
  expectedBenefit?: string
  priority: number
}

/**
 * AI决策接口
 */
export const aiApi = {
  /**
   * 获取综合AI决策建议
   */
  getComprehensiveAdvice: () =>
    request.get<AIDecisionResponse[]>('/api/v1/ai/comprehensive-advice'),

  /**
   * 获取库存优化建议
   */
  getInventoryAdvice: () =>
    request.get<AIDecisionResponse>('/api/v1/ai/inventory-advice'),

  /**
   * 获取财务优化建议
   */
  getFinancialAdvice: () =>
    request.get<AIDecisionResponse>('/api/v1/ai/financial-advice'),

  /**
   * 获取销售优化建议
   */
  getSalesAdvice: () =>
    request.get<AIDecisionResponse>('/api/v1/ai/sales-advice'),

  /**
   * 获取运营优化建议
   */
  getOperationalAdvice: () =>
    request.get<AIDecisionResponse>('/api/v1/ai/operational-advice'),

  /**
   * 风险评估和预警
   */
  getRiskAssessment: () =>
    request.get<{
      overallRisk: string
      risks: string[]
      assessmentTime: number
    }>('/api/v1/ai/risk-assessment'),

  /**
   * 获取AI洞察报告
   */
  getInsightsReport: () =>
    request.get<{
      aiDecisions: AIDecisionResponse[]
      riskAssessment: any
      summary: string
      generatedTime: number
    }>('/api/v1/ai/insights-report')
}