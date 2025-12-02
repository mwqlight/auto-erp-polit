package com.enterprise.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * AI库存优化响应DTO
 * 
 * @author Auto ERP Team
 */
@Data
@Schema(description = "AI库存优化响应结果")
public class InventoryOptimizationResponse {

    @Schema(description = "优化时间戳")
    private String timestamp;

    @Schema(description = "优化ID")
    private String optimizationId;

    @Schema(description = "总体优化效果")
    private OverallOptimization overallOptimization;

    @Schema(description = "产品级优化建议")
    private List<ProductOptimization> productOptimizations;

    @Schema(description = "成本效益分析")
    private CostBenefitAnalysis costBenefitAnalysis;

    @Schema(description = "风险分析")
    private RiskAnalysis riskAnalysis;

    @Schema(description = "AI洞察和建议")
    private List<AiInsight> aiInsights;

    @Data
    @Schema(description = "总体优化效果")
    public static class OverallOptimization {
        
        @Schema(description = "预期总成本节省（百分比）")
        private BigDecimal expectedCostSaving;
        
        @Schema(description = "预期服务水平提升（百分比）")
        private BigDecimal expectedServiceLevelImprovement;
        
        @Schema(description = "库存周转率提升（百分比）")
        private BigDecimal inventoryTurnoverImprovement;
        
        @Schema(description = "总体优化评分（0-100）")
        private BigDecimal overallScore;
        
        @Schema(description = "优化状态", allowableValues = {"SUCCESS", "PARTIAL_SUCCESS", "FAILED"})
        private String status;
    }

    @Data
    @Schema(description = "产品级优化建议")
    public static class ProductOptimization {
        
        @Schema(description = "产品SKU")
        private String sku;
        
        @Schema(description = "产品名称")
        private String productName;
        
        @Schema(description = "当前库存水平")
        private Integer currentStock;
        
        @Schema(description = "推荐库存水平")
        private Integer recommendedStock;
        
        @Schema(description = "安全库存水平")
        private Integer safetyStock;
        
        @Schema(description = "再订货点")
        private Integer reorderPoint;
        
        @Schema(description = "经济订货批量")
        private Integer economicOrderQuantity;
        
        @Schema(description = "预期服务水平")
        private BigDecimal expectedServiceLevel;
        
        @Schema(description = "预期缺货概率")
        private BigDecimal stockoutProbability;
        
        @Schema(description = "优化类型", allowableValues = {"INCREASE", "DECREASE", "MAINTAIN"})
        private String optimizationType;
        
        @Schema(description = "置信度（0-1）")
        private BigDecimal confidence;
        
        @Schema(description = "关键指标")
        private Map<String, Object> keyMetrics;
    }

    @Data
    @Schema(description = "成本效益分析")
    public static class CostBenefitAnalysis {
        
        @Schema(description = "预期年化成本节省")
        private BigDecimal annualCostSaving;
        
        @Schema(description = "投资回报率（百分比）")
        private BigDecimal returnOnInvestment;
        
        @Schema(description = "回收期（月）")
        private Integer paybackPeriodMonths;
        
        @Schema(description = "净现值")
        private BigDecimal netPresentValue;
        
        @Schema(description = "成本构成分析")
        private Map<String, BigDecimal> costBreakdown;
        
        @Schema(description = "效益构成分析")
        private Map<String, BigDecimal> benefitBreakdown;
    }

    @Data
    @Schema(description = "风险分析")
    public static class RiskAnalysis {
        
        @Schema(description = "总体风险评分（0-100）")
        private BigDecimal overallRiskScore;
        
        @Schema(description = "风险等级", allowableValues = {"LOW", "MEDIUM", "HIGH", "CRITICAL"})
        private String riskLevel;
        
        @Schema(description = "主要风险因素")
        private List<RiskFactor> riskFactors;
        
        @Schema(description = "风险缓解建议")
        private List<String> mitigationSuggestions;
    }

    @Data
    @Schema(description = "风险因素")
    public static class RiskFactor {
        
        @Schema(description = "风险因素名称")
        private String factorName;
        
        @Schema(description = "风险描述")
        private String description;
        
        @Schema(description = "风险概率（0-1）")
        private BigDecimal probability;
        
        @Schema(description = "风险影响评分（0-100）")
        private BigDecimal impactScore;
        
        @Schema(description = "风险等级", allowableValues = {"LOW", "MEDIUM", "HIGH", "CRITICAL"})
        private String riskLevel;
    }

    @Data
    @Schema(description = "AI洞察和建议")
    public static class AiInsight {
        
        @Schema(description = "洞察ID")
        private String insightId;
        
        @Schema(description = "洞察标题")
        private String title;
        
        @Schema(description = "洞察描述")
        private String description;
        
        @Schema(description = "洞察类型", allowableValues = {"OPPORTUNITY", "RISK", "RECOMMENDATION"})
        private String insightType;
        
        @Schema(description = "置信度（0-1）")
        private BigDecimal confidence;
        
        @Schema(description = "预期影响")
        private BigDecimal expectedImpact;
        
        @Schema(description = "实施优先级", allowableValues = {"LOW", "MEDIUM", "HIGH", "CRITICAL"})
        private String implementationPriority;
        
        @Schema(description = "相关产品SKU列表")
        private List<String> relatedSkus;
        
        @Schema(description = "建议行动")
        private List<String> recommendedActions;
    }

    // 枚举类型定义
    public enum OptimizationStatus {
        SUCCESS, PARTIAL_SUCCESS, FAILED
    }

    public enum OptimizationType {
        INCREASE, DECREASE, MAINTAIN
    }

    public enum RiskLevel {
        LOW, MEDIUM, HIGH, CRITICAL
    }

    public enum InsightType {
        OPPORTUNITY, RISK, RECOMMENDATION
    }

    public enum ImplementationPriority {
        LOW, MEDIUM, HIGH, CRITICAL
    }
}