/**
 * 企业健康度相关类型定义
 */

export interface EnterpriseHealthResponse {
  timestamp: string;
  overallHealthScore: number;
  status: HealthStatus;
  domains: Record<string, DomainHealth>;
  alerts: Alert[];
  aiInsights: AiInsight[];
}

export enum HealthStatus {
  HEALTHY = 'HEALTHY',
  AT_RISK = 'AT_RISK',
  CRITICAL = 'CRITICAL'
}

export interface DomainHealth {
  score: number;
  status: HealthStatus;
  keyMetrics: Record<string, KeyMetric>;
}

export interface KeyMetric {
  value: number | string;
  trend?: Trend;
  trendRate?: number;
  forecast?: number;
  benchmark?: number;
  target?: number;
  threshold?: number;
  optimalRange?: number[];
  alertLevel?: AlertLevel;
  conversionRate?: number;
  salesCycle?: number;
  criticalRoles?: string[];
}

export enum Trend {
  UP = 'UP',
  DOWN = 'DOWN',
  STABLE = 'STABLE'
}

export enum AlertLevel {
  INFO = 'INFO',
  WARNING = 'WARNING',
  CRITICAL = 'CRITICAL'
}

export interface Alert {
  id: string;
  domain: string;
  type: string;
  level: AlertLevel;
  title: string;
  description: string;
  impactScore: number;
  recommendedActions: string[];
  timeframe?: string;
  confidence?: number;
  affectedRoles?: string[];
}

export interface AiInsight {
  id: string;
  title: string;
  description: string;
  confidence: number;
  potentialImpact: number;
  implementationComplexity: ImplementationComplexity;
}

export enum ImplementationComplexity {
  LOW = 'LOW',
  MEDIUM = 'MEDIUM',
  HIGH = 'HIGH'
}