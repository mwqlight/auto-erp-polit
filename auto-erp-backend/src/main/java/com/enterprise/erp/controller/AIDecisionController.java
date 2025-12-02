package com.enterprise.erp.controller;

import com.enterprise.erp.dto.response.AIDecisionResponse;
import com.enterprise.erp.dto.response.CommonResponse;
import com.enterprise.erp.service.AIDecisionService;
import com.enterprise.erp.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * AI决策控制器
 */
@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
@Tag(name = "AI决策管理", description = "AI智能决策和建议API")
public class AIDecisionController {

    private final AIDecisionService aiDecisionService;
    private final DashboardService dashboardService;

    @Operation(summary = "获取综合AI决策建议")
    @GetMapping("/comprehensive-advice")
    public CommonResponse<List<AIDecisionResponse>> getComprehensiveAdvice() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decisions = aiDecisionService.getComprehensiveAdvice(dashboardData);
            return CommonResponse.success(decisions);
        } catch (Exception e) {
            return CommonResponse.error(500, "获取AI决策建议失败: " + e.getMessage());
        }
    }

    @Operation(summary = "获取库存优化建议")
    @GetMapping("/inventory-advice")
    public CommonResponse<AIDecisionResponse> getInventoryAdvice() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decision = aiDecisionService.getInventoryOptimizationAdvice(dashboardData);
            return CommonResponse.success(decision);
        } catch (Exception e) {
            return CommonResponse.error(500, "获取库存优化建议失败: " + e.getMessage());
        }
    }

    @Operation(summary = "获取财务优化建议")
    @GetMapping("/financial-advice")
    public CommonResponse<AIDecisionResponse> getFinancialAdvice() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decision = aiDecisionService.getFinancialOptimizationAdvice(dashboardData);
            return CommonResponse.success(decision);
        } catch (Exception e) {
            return CommonResponse.error(500, "获取财务优化建议失败: " + e.getMessage());
        }
    }

    @Operation(summary = "获取销售优化建议")
    @GetMapping("/sales-advice")
    public CommonResponse<AIDecisionResponse> getSalesAdvice() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decision = aiDecisionService.getSalesOptimizationAdvice(dashboardData);
            return CommonResponse.success(decision);
        } catch (Exception e) {
            return CommonResponse.error(500, "获取销售优化建议失败: " + e.getMessage());
        }
    }

    @Operation(summary = "获取运营优化建议")
    @GetMapping("/operational-advice")
    public CommonResponse<AIDecisionResponse> getOperationalAdvice() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decision = aiDecisionService.getOperationalOptimizationAdvice(dashboardData);
            return CommonResponse.success(decision);
        } catch (Exception e) {
            return CommonResponse.error(500, "获取运营优化建议失败: " + e.getMessage());
        }
    }

    @Operation(summary = "风险评估和预警")
    @GetMapping("/risk-assessment")
    public CommonResponse<Map<String, Object>> getRiskAssessment() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var assessment = aiDecisionService.riskAssessment(dashboardData);
            return CommonResponse.success(assessment);
        } catch (Exception e) {
            return CommonResponse.error(500, "风险评估失败: " + e.getMessage());
        }
    }

    @Operation(summary = "获取AI洞察报告")
    @GetMapping("/insights-report")
    public CommonResponse<Map<String, Object>> getInsightsReport() {
        try {
            var dashboardData = dashboardService.getDashboardOverview();
            var decisions = aiDecisionService.getComprehensiveAdvice(dashboardData);
            var assessment = aiDecisionService.riskAssessment(dashboardData);
            
            Map<String, Object> report = Map.of(
                "aiDecisions", decisions,
                "riskAssessment", assessment,
                "summary", generateSummary(decisions, assessment),
                "generatedTime", System.currentTimeMillis()
            );
            
            return CommonResponse.success(report);
        } catch (Exception e) {
            return CommonResponse.error(500, "生成AI洞察报告失败: " + e.getMessage());
        }
    }

    private String generateSummary(List<AIDecisionResponse> decisions, Map<String, Object> assessment) {
        StringBuilder summary = new StringBuilder();
        summary.append("AI智能分析报告\n");
        summary.append("================\n\n");
        
        // 添加风险评估摘要
        String overallRisk = (String) assessment.get("overallRisk");
        summary.append(String.format("总体风险等级: %s\n", overallRisk));
        
        // 添加决策建议摘要
        summary.append("\n主要优化建议:\n");
        for (int i = 0; i < Math.min(decisions.size(), 3); i++) {
            AIDecisionResponse decision = decisions.get(i);
            summary.append(String.format("%d. %s (置信度: %.1f%%)\n", 
                i + 1, decision.getType(), decision.getConfidence() * 100));
        }
        
        summary.append("\n建议优先实施前3项高置信度决策。");
        
        return summary.toString();
    }
}