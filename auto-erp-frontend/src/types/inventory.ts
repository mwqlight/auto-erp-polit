/**
 * AI库存优化相关类型定义
 */

export interface InventoryOptimizationRequest {
  skus: string[];
  forecastPeriod?: number;
  serviceLevelTarget?: number;
  holdingCostRate?: number;
  stockoutCostRate?: number;
  considerSeasonality?: boolean;
  considerPromotions?: boolean;
  considerLeadTime?: boolean;
  optimizationGoal?: OptimizationGoal;
  historicalDataDays?: number;
}

export enum OptimizationGoal {
  COST_MINIMIZATION = 'COST_MINIMIZATION',
  SERVICE_LEVEL_MAXIMIZATION = 'SERVICE_LEVEL_MAXIMIZATION',
  BALANCED = 'BALANCED'
}

export interface InventoryOptimizationResponse {
  timestamp: string;
  optimizationId: string;
  overallOptimization: OverallOptimization;
  productOptimizations: ProductOptimization[];
  costBenefitAnalysis: CostBenefitAnalysis;
  riskAnalysis: RiskAnalysis;
  aiInsights: AiInsight[];
}

export interface OverallOptimization {
  expectedCostSaving: number;
  expectedServiceLevelImprovement: number;
  inventoryTurnoverImprovement: number;
  overallScore: number;
  status: OptimizationStatus;
}

export enum OptimizationStatus {
  SUCCESS = 'SUCCESS',
  PARTIAL_SUCCESS = 'PARTIAL_SUCCESS',
  FAILED = 'FAILED'
}

export interface ProductOptimization {
  sku: string;
  productName: string;
  currentStock: number;
  recommendedStock: number;
  safetyStock: number;
  reorderPoint: number;
  economicOrderQuantity: number;
  expectedServiceLevel: number;
  stockoutProbability: number;
  optimizationType: OptimizationType;
  confidence: number;
  keyMetrics: Record<string, any>;
}

export enum OptimizationType {
  INCREASE = 'INCREASE',
  DECREASE = 'DECREASE',
  MAINTAIN = 'MAINTAIN'
}

export interface CostBenefitAnalysis {
  annualCostSaving: number;
  returnOnInvestment: number;
  paybackPeriodMonths: number;
  netPresentValue: number;
  costBreakdown: Record<string, number>;
  benefitBreakdown: Record<string, number>;
}

export interface RiskAnalysis {
  overallRiskScore: number;
  riskLevel: RiskLevel;
  riskFactors: RiskFactor[];
  mitigationSuggestions: string[];
}

export enum RiskLevel {
  LOW = 'LOW',
  MEDIUM = 'MEDIUM',
  HIGH = 'HIGH',
  CRITICAL = 'CRITICAL'
}

export interface RiskFactor {
  factorName: string;
  description: string;
  probability: number;
  impactScore: number;
  riskLevel: RiskLevel;
}

export interface AiInsight {
  insightId: string;
  title: string;
  description: string;
  insightType: InsightType;
  confidence: number;
  expectedImpact: number;
  implementationPriority: ImplementationPriority;
  relatedSkus: string[];
  recommendedActions: string[];
}

export enum InsightType {
  OPPORTUNITY = 'OPPORTUNITY',
  RISK = 'RISK',
  RECOMMENDATION = 'RECOMMENDATION'
}

export enum ImplementationPriority {
  LOW = 'LOW',
  MEDIUM = 'MEDIUM',
  HIGH = 'HIGH',
  CRITICAL = 'CRITICAL'
}