package com.enterprise.service.impl;

import com.enterprise.dto.response.EnterpriseHealthResponse;
import com.enterprise.service.EnterpriseHealthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 企业健康度服务实现类
 * 
 * @author Auto ERP Team
 */
@Slf4j
@Service
public class EnterpriseHealthServiceImpl implements EnterpriseHealthService {

    private static final DateTimeFormatter TIMESTAMP_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

    @Override
    public EnterpriseHealthResponse getEnterpriseHealth(String include) {
        log.info("获取企业健康度数据，包含业务域: {}", include);
        
        EnterpriseHealthResponse response = new EnterpriseHealthResponse();
        response.setTimestamp(LocalDateTime.now().format(TIMESTAMP_FORMATTER));
        
        // 构建业务域健康度
        Map<String, EnterpriseHealthResponse.DomainHealth> domains = new HashMap<>();
        
        if (include == null || include.contains("finance")) {
            domains.put("finance", getFinanceHealth());
        }
        
        if (include == null || include.contains("operations")) {
            domains.put("operations", getOperationsHealth());
        }
        
        if (include == null || include.contains("sales")) {
            domains.put("sales", getSalesHealth());
        }
        
        if (include == null || include.contains("hr")) {
            domains.put("hr", getHrHealth());
        }
        
        response.setDomains(domains);
        
        // 计算总体健康度评分
        BigDecimal overallScore = calculateOverallHealthScore(domains);
        response.setOverallHealthScore(overallScore);
        response.setStatus(determineOverallStatus(overallScore));
        
        // 生成预警和AI洞察
        response.setAlerts(generateAlerts());
        response.setAiInsights(generateAiInsights());
        
        return response;
    }

    @Override
    public EnterpriseHealthResponse.DomainHealth getFinanceHealth() {
        EnterpriseHealthResponse.DomainHealth health = new EnterpriseHealthResponse.DomainHealth();
        health.setScore(new BigDecimal("78.3"));
        health.setStatus(EnterpriseHealthResponse.HealthStatus.AT_RISK);
        
        Map<String, EnterpriseHealthResponse.KeyMetric> metrics = new HashMap<>();
        
        // 现金流指标
        EnterpriseHealthResponse.KeyMetric cashFlow = new EnterpriseHealthResponse.KeyMetric();
        cashFlow.setValue(1520000);
        cashFlow.setTrend(EnterpriseHealthResponse.Trend.DOWN);
        cashFlow.setTrendRate(new BigDecimal("-5.2"));
        cashFlow.setForecast(980000);
        cashFlow.setAlertLevel(EnterpriseHealthResponse.AlertLevel.WARNING);
        metrics.put("cashFlow", cashFlow);
        
        // 利润率指标
        EnterpriseHealthResponse.KeyMetric profitMargin = new EnterpriseHealthResponse.KeyMetric();
        profitMargin.setValue(new BigDecimal("23.5"));
        profitMargin.setTrend(EnterpriseHealthResponse.Trend.STABLE);
        profitMargin.setBenchmark(new BigDecimal("25.0"));
        metrics.put("profitMargin", profitMargin);
        
        // 负债率指标
        EnterpriseHealthResponse.KeyMetric debtToEquity = new EnterpriseHealthResponse.KeyMetric();
        debtToEquity.setValue(new BigDecimal("0.65"));
        debtToEquity.setTrend(EnterpriseHealthResponse.Trend.UP);
        debtToEquity.setThreshold(new BigDecimal("0.7"));
        metrics.put("debtToEquity", debtToEquity);
        
        health.setKeyMetrics(metrics);
        return health;
    }

    @Override
    public EnterpriseHealthResponse.DomainHealth getOperationsHealth() {
        EnterpriseHealthResponse.DomainHealth health = new EnterpriseHealthResponse.DomainHealth();
        health.setScore(new BigDecimal("85.7"));
        health.setStatus(EnterpriseHealthResponse.HealthStatus.HEALTHY);
        
        Map<String, EnterpriseHealthResponse.KeyMetric> metrics = new HashMap<>();
        
        // 准时交付率
        EnterpriseHealthResponse.KeyMetric otdRate = new EnterpriseHealthResponse.KeyMetric();
        otdRate.setValue(new BigDecimal("96.8"));
        otdRate.setTrend(EnterpriseHealthResponse.Trend.UP);
        otdRate.setTarget(new BigDecimal("95.0"));
        metrics.put("otdRate", otdRate);
        
        // 库存周转率
        EnterpriseHealthResponse.KeyMetric inventoryTurnover = new EnterpriseHealthResponse.KeyMetric();
        inventoryTurnover.setValue(new BigDecimal("8.3"));
        inventoryTurnover.setTrend(EnterpriseHealthResponse.Trend.STABLE);
        inventoryTurnover.setBenchmark(new BigDecimal("7.5"));
        metrics.put("inventoryTurnover", inventoryTurnover);
        
        // 产能利用率
        EnterpriseHealthResponse.KeyMetric capacityUtilization = new EnterpriseHealthResponse.KeyMetric();
        capacityUtilization.setValue(new BigDecimal("78.4"));
        capacityUtilization.setTrend(EnterpriseHealthResponse.Trend.UP);
        capacityUtilization.setOptimalRange(Arrays.asList(70, 85));
        metrics.put("capacityUtilization", capacityUtilization);
        
        health.setKeyMetrics(metrics);
        return health;
    }

    @Override
    public EnterpriseHealthResponse.DomainHealth getSalesHealth() {
        EnterpriseHealthResponse.DomainHealth health = new EnterpriseHealthResponse.DomainHealth();
        health.setScore(new BigDecimal("88.2"));
        health.setStatus(EnterpriseHealthResponse.HealthStatus.HEALTHY);
        
        Map<String, EnterpriseHealthResponse.KeyMetric> metrics = new HashMap<>();
        
        // 收入增长率
        EnterpriseHealthResponse.KeyMetric revenueGrowth = new EnterpriseHealthResponse.KeyMetric();
        revenueGrowth.setValue(new BigDecimal("15.3"));
        revenueGrowth.setTrend(EnterpriseHealthResponse.Trend.UP);
        revenueGrowth.setTarget(new BigDecimal("12.0"));
        metrics.put("revenueGrowth", revenueGrowth);
        
        // 销售管道健康度
        EnterpriseHealthResponse.KeyMetric pipelineHealth = new EnterpriseHealthResponse.KeyMetric();
        pipelineHealth.setValue("STRONG");
        pipelineHealth.setConversionRate(new BigDecimal("28.5"));
        pipelineHealth.setSalesCycle(45);
        metrics.put("pipelineHealth", pipelineHealth);
        
        // 客户留存率
        EnterpriseHealthResponse.KeyMetric customerRetention = new EnterpriseHealthResponse.KeyMetric();
        customerRetention.setValue(new BigDecimal("92.5"));
        customerRetention.setTrend(EnterpriseHealthResponse.Trend.STABLE);
        customerRetention.setBenchmark(new BigDecimal("90.0"));
        metrics.put("customerRetention", customerRetention);
        
        health.setKeyMetrics(metrics);
        return health;
    }

    @Override
    public EnterpriseHealthResponse.DomainHealth getHrHealth() {
        EnterpriseHealthResponse.DomainHealth health = new EnterpriseHealthResponse.DomainHealth();
        health.setScore(new BigDecimal("76.8"));
        health.setStatus(EnterpriseHealthResponse.HealthStatus.AT_RISK);
        
        Map<String, EnterpriseHealthResponse.KeyMetric> metrics = new HashMap<>();
        
        // 人才留存率
        EnterpriseHealthResponse.KeyMetric talentRetention = new EnterpriseHealthResponse.KeyMetric();
        talentRetention.setValue(new BigDecimal("83.5"));
        talentRetention.setTrend(EnterpriseHealthResponse.Trend.DOWN);
        talentRetention.setAlertLevel(EnterpriseHealthResponse.AlertLevel.WARNING);
        metrics.put("talentRetention", talentRetention);
        
        // 技能缺口
        EnterpriseHealthResponse.KeyMetric skillsGap = new EnterpriseHealthResponse.KeyMetric();
        skillsGap.setValue(new BigDecimal("25.7"));
        skillsGap.setTrend(EnterpriseHealthResponse.Trend.UP);
        skillsGap.setCriticalRoles(Arrays.asList("Data Scientist", "Cloud Architect"));
        metrics.put("skillsGap", skillsGap);
        
        // 生产力指数
        EnterpriseHealthResponse.KeyMetric productivityIndex = new EnterpriseHealthResponse.KeyMetric();
        productivityIndex.setValue(new BigDecimal("105.3"));
        productivityIndex.setTrend(EnterpriseHealthResponse.Trend.UP);
        productivityIndex.setBenchmark(new BigDecimal("100.0"));
        metrics.put("productivityIndex", productivityIndex);
        
        health.setKeyMetrics(metrics);
        return health;
    }

    @Override
    public List<EnterpriseHealthResponse.Alert> generateAlerts() {
        List<EnterpriseHealthResponse.Alert> alerts = new ArrayList<>();
        
        // 现金流预警
        EnterpriseHealthResponse.Alert cashFlowAlert = new EnterpriseHealthResponse.Alert();
        cashFlowAlert.setId("ALT-" + System.currentTimeMillis() + "-001");
        cashFlowAlert.setDomain("finance");
        cashFlowAlert.setType("CASH_FLOW");
        cashFlowAlert.setLevel(EnterpriseHealthResponse.AlertLevel.WARNING);
        cashFlowAlert.setTitle("30天现金流预警");
        cashFlowAlert.setDescription("预测30天后现金流将降至安全线以下，建议采取措施");
        cashFlowAlert.setImpactScore(85);
        cashFlowAlert.setRecommendedActions(Arrays.asList(
            "加速应收账款回收",
            "推迟非关键资本支出", 
            "探索短期融资选项"
        ));
        cashFlowAlert.setTimeframe("2023-11-01");
        cashFlowAlert.setConfidence(new BigDecimal("0.92"));
        alerts.add(cashFlowAlert);
        
        // 人才流失风险预警
        EnterpriseHealthResponse.Alert talentRiskAlert = new EnterpriseHealthResponse.Alert();
        talentRiskAlert.setId("ALT-" + System.currentTimeMillis() + "-002");
        talentRiskAlert.setDomain("hr");
        talentRiskAlert.setType("TALENT_RISK");
        talentRiskAlert.setLevel(EnterpriseHealthResponse.AlertLevel.WARNING);
        talentRiskAlert.setTitle("关键人才流失风险");
        talentRiskAlert.setDescription("数据显示3名关键数据科学家存在高流失风险");
        talentRiskAlert.setImpactScore(78);
        talentRiskAlert.setRecommendedActions(Arrays.asList(
            "启动保留计划",
            "技能转移规划",
            "竞争性薪酬评估"
        ));
        talentRiskAlert.setAffectedRoles(Arrays.asList("Data Scientist"));
        talentRiskAlert.setConfidence(new BigDecimal("0.87"));
        alerts.add(talentRiskAlert);
        
        return alerts;
    }

    @Override
    public List<EnterpriseHealthResponse.AiInsight> generateAiInsights() {
        List<EnterpriseHealthResponse.AiInsight> insights = new ArrayList<>();
        
        // 供应链优化机会
        EnterpriseHealthResponse.AiInsight supplyChainInsight = new EnterpriseHealthResponse.AiInsight();
        supplyChainInsight.setId("INS-" + System.currentTimeMillis() + "-001");
        supplyChainInsight.setTitle("供应链优化机会");
        supplyChainInsight.setDescription("通过重新分配采购份额，预计可降低总采购成本4.2%");
        supplyChainInsight.setConfidence(new BigDecimal("0.89"));
        supplyChainInsight.setPotentialImpact(new BigDecimal("1250000"));
        supplyChainInsight.setImplementationComplexity(
            EnterpriseHealthResponse.ImplementationComplexity.MEDIUM
        );
        insights.add(supplyChainInsight);
        
        return insights;
    }

    /**
     * 计算总体健康度评分
     */
    private BigDecimal calculateOverallHealthScore(
        Map<String, EnterpriseHealthResponse.DomainHealth> domains) {
        
        if (domains.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal totalScore = domains.values().stream()
            .map(EnterpriseHealthResponse.DomainHealth::getScore)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        return totalScore.divide(new BigDecimal(domains.size()), 1, RoundingMode.HALF_UP);
    }

    /**
     * 确定总体状态
     */
    private EnterpriseHealthResponse.HealthStatus determineOverallStatus(BigDecimal score) {
        if (score.compareTo(new BigDecimal("85")) >= 0) {
            return EnterpriseHealthResponse.HealthStatus.HEALTHY;
        } else if (score.compareTo(new BigDecimal("70")) >= 0) {
            return EnterpriseHealthResponse.HealthStatus.AT_RISK;
        } else {
            return EnterpriseHealthResponse.HealthStatus.CRITICAL;
        }
    }
}