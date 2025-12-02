package com.enterprise.service;

import com.enterprise.dto.response.EnterpriseHealthResponse;

/**
 * 企业健康度服务接口
 * 
 * @author Auto ERP Team
 */
public interface EnterpriseHealthService {
    
    /**
     * 获取企业整体健康度
     * 
     * @param include 包含的业务域
     * @return 企业健康度响应
     */
    EnterpriseHealthResponse getEnterpriseHealth(String include);
    
    /**
     * 获取财务健康度
     * 
     * @return 财务健康度
     */
    EnterpriseHealthResponse.DomainHealth getFinanceHealth();
    
    /**
     * 获取运营健康度
     * 
     * @return 运营健康度
     */
    EnterpriseHealthResponse.DomainHealth getOperationsHealth();
    
    /**
     * 获取销售健康度
     * 
     * @return 销售健康度
     */
    EnterpriseHealthResponse.DomainHealth getSalesHealth();
    
    /**
     * 获取人力资源健康度
     * 
     * @return 人力资源健康度
     */
    EnterpriseHealthResponse.DomainHealth getHrHealth();
    
    /**
     * 生成预警信息
     * 
     * @return 预警列表
     */
    java.util.List<EnterpriseHealthResponse.Alert> generateAlerts();
    
    /**
     * 生成AI洞察
     * 
     * @return AI洞察列表
     */
    java.util.List<EnterpriseHealthResponse.AiInsight> generateAiInsights();
}