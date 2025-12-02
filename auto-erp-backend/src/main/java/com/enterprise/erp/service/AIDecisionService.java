package com.enterprise.erp.service;

import com.enterprise.erp.dto.response.AIDecisionResponse;
import com.enterprise.erp.dto.response.DashboardDataResponse;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * AI决策服务
 * 提供基于数据分析的智能决策建议
 */
@Service
public class AIDecisionService {

    /**
     * 获取库存优化建议
     */
    public AIDecisionResponse getInventoryOptimizationAdvice(DashboardDataResponse dashboardData) {
        AIDecisionResponse response = new AIDecisionResponse();
        response.setType("库存优化");
        response.setConfidence(0.85);
        
        List<String> recommendations = new ArrayList<>();
        
        // 基于库存数据分析
        if (dashboardData.getInventoryStatistics() != null) {
            double turnoverRate = dashboardData.getInventoryStatistics().getTurnoverRate();
            int lowStockCount = dashboardData.getInventoryStatistics().getLowStockCount();
            int overStockCount = dashboardData.getInventoryStatistics().getOverStockCount();
            
            if (turnoverRate < 2.0) {
                recommendations.add("库存周转率较低，建议优化采购策略，减少库存积压");
            }
            
            if (lowStockCount > 5) {
                recommendations.add(String.format("有%d个产品库存低于安全水平，建议及时补货", lowStockCount));
            }
            
            if (overStockCount > 3) {
                recommendations.add(String.format("有%d个产品库存积压严重，建议促销或调整生产计划", overStockCount));
            }
        }
        
        // 如果没有具体建议，提供通用建议
        if (recommendations.isEmpty()) {
            recommendations.add("当前库存管理状况良好，继续保持现有策略");
        }
        
        response.setRecommendations(recommendations);
        response.setImpactLevel("中等");
        response.setImplementationTime("2-4周");
        
        return response;
    }
    
    /**
     * 获取财务优化建议
     */
    public AIDecisionResponse getFinancialOptimizationAdvice(DashboardDataResponse dashboardData) {
        AIDecisionResponse response = new AIDecisionResponse();
        response.setType("财务优化");
        response.setConfidence(0.78);
        
        List<String> recommendations = new ArrayList<>();
        
        if (dashboardData.getFinancialStatistics() != null) {
            double profitMargin = dashboardData.getFinancialStatistics().getProfitMargin();
            double revenueGrowth = dashboardData.getFinancialStatistics().getRevenueGrowth();
            double expenseRatio = dashboardData.getFinancialStatistics().getExpenseRatio();
            
            if (profitMargin < 0.1) {
                recommendations.add("利润率较低，建议优化成本结构或调整产品定价");
            }
            
            if (revenueGrowth < 0) {
                recommendations.add("收入增长为负，建议加强市场推广和销售策略");
            }
            
            if (expenseRatio > 0.7) {
                recommendations.add("费用率较高，建议控制运营成本，提高效率");
            }
        }
        
        if (recommendations.isEmpty()) {
            recommendations.add("财务状况良好，建议关注长期投资和风险控制");
        }
        
        response.setRecommendations(recommendations);
        response.setImpactLevel("高");
        response.setImplementationTime("1-3个月");
        
        return response;
    }
    
    /**
     * 获取销售优化建议
     */
    public AIDecisionResponse getSalesOptimizationAdvice(DashboardDataResponse dashboardData) {
        AIDecisionResponse response = new AIDecisionResponse();
        response.setType("销售优化");
        response.setConfidence(0.82);
        
        List<String> recommendations = new ArrayList<>();
        
        if (dashboardData.getSalesStatistics() != null) {
            double conversionRate = dashboardData.getSalesStatistics().getConversionRate();
            double customerRetention = dashboardData.getSalesStatistics().getCustomerRetention();
            double averageOrderValue = dashboardData.getSalesStatistics().getAverageOrderValue();
            
            if (conversionRate < 0.05) {
                recommendations.add("转化率较低，建议优化销售流程和客户跟进策略");
            }
            
            if (customerRetention < 0.6) {
                recommendations.add("客户留存率较低，建议加强客户关系管理和售后服务");
            }
            
            if (averageOrderValue < 1000) {
                recommendations.add("平均订单价值较低，建议推广高价值产品和交叉销售");
            }
        }
        
        if (recommendations.isEmpty()) {
            recommendations.add("销售表现良好，建议拓展新市场和客户群体");
        }
        
        response.setRecommendations(recommendations);
        response.setImpactLevel("高");
        response.setImplementationTime("1-2个月");
        
        return response;
    }
    
    /**
     * 获取运营优化建议
     */
    public AIDecisionResponse getOperationalOptimizationAdvice(DashboardDataResponse dashboardData) {
        AIDecisionResponse response = new AIDecisionResponse();
        response.setType("运营优化");
        response.setConfidence(0.75);
        
        List<String> recommendations = new ArrayList<>();
        
        if (dashboardData.getEmployeeStatistics() != null) {
            double productivity = dashboardData.getEmployeeStatistics().getProductivity();
            double satisfaction = dashboardData.getEmployeeStatistics().getSatisfaction();
            double turnoverRate = dashboardData.getEmployeeStatistics().getTurnoverRate();
            
            if (productivity < 0.8) {
                recommendations.add("员工生产力较低，建议优化工作流程和培训体系");
            }
            
            if (satisfaction < 0.7) {
                recommendations.add("员工满意度较低，建议改善工作环境和激励机制");
            }
            
            if (turnoverRate > 0.15) {
                recommendations.add("员工流失率较高，建议加强人才保留策略");
            }
        }
        
        if (recommendations.isEmpty()) {
            recommendations.add("运营状况良好，建议持续改进流程和效率");
        }
        
        response.setRecommendations(recommendations);
        response.setImpactLevel("中等");
        response.setImplementationTime("3-6个月");
        
        return response;
    }
    
    /**
     * 获取综合AI决策建议
     */
    public List<AIDecisionResponse> getComprehensiveAdvice(DashboardDataResponse dashboardData) {
        List<AIDecisionResponse> decisions = new ArrayList<>();
        
        decisions.add(getInventoryOptimizationAdvice(dashboardData));
        decisions.add(getFinancialOptimizationAdvice(dashboardData));
        decisions.add(getSalesOptimizationAdvice(dashboardData));
        decisions.add(getOperationalOptimizationAdvice(dashboardData));
        
        // 按置信度排序
        decisions.sort((a, b) -> Double.compare(b.getConfidence(), a.getConfidence()));
        
        return decisions;
    }
    
    /**
     * 风险评估和预警
     */
    public Map<String, Object> riskAssessment(DashboardDataResponse dashboardData) {
        Map<String, Object> assessment = new HashMap<>();
        List<String> risks = new ArrayList<>();
        String overallRisk = "低";
        
        // 财务风险评估
        if (dashboardData.getFinancialStatistics() != null) {
            if (dashboardData.getFinancialStatistics().getCashFlow() < 0) {
                risks.add("现金流为负，存在短期偿债风险");
                overallRisk = "高";
            }
            
            if (dashboardData.getFinancialStatistics().getDebtRatio() > 0.6) {
                risks.add("负债率较高，财务杠杆风险较大");
                overallRisk = overallRisk.equals("高") ? "高" : "中等";
            }
        }
        
        // 库存风险评估
        if (dashboardData.getInventoryStatistics() != null) {
            if (dashboardData.getInventoryStatistics().getLowStockCount() > 10) {
                risks.add("多个产品库存不足，可能影响正常运营");
                overallRisk = overallRisk.equals("高") ? "高" : "中等";
            }
        }
        
        // 销售风险评估
        if (dashboardData.getSalesStatistics() != null) {
            if (dashboardData.getSalesStatistics().getRevenueGrowth() < -0.1) {
                risks.add("收入大幅下滑，市场表现不佳");
                overallRisk = overallRisk.equals("高") ? "高" : "中等";
            }
        }
        
        assessment.put("overallRisk", overallRisk);
        assessment.put("risks", risks);
        assessment.put("assessmentTime", new Date());
        
        return assessment;
    }
}