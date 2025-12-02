package com.enterprise.erp.dto.response;

import lombok.Data;
import java.util.List;

/**
 * AI决策响应DTO
 */
@Data
public class AIDecisionResponse {
    
    /**
     * 决策类型
     */
    private String type;
    
    /**
     * 置信度（0-1）
     */
    private double confidence;
    
    /**
     * 建议列表
     */
    private List<String> recommendations;
    
    /**
     * 影响级别（高/中/低）
     */
    private String impactLevel;
    
    /**
     * 实施时间预估
     */
    private String implementationTime;
    
    /**
     * 预期收益
     */
    private String expectedBenefit;
    
    /**
     * 优先级（1-10）
     */
    private int priority;
}