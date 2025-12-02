package com.enterprise.dto.response;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 企业健康度响应DTO
 * 
 * @author Auto ERP Team
 */
@Data
@Accessors(chain = true)
public class EnterpriseHealthResponse {
    
    /**
     * 时间戳
     */
    private String timestamp;
    
    /**
     * 总体健康度评分
     */
    private BigDecimal overallHealthScore;
    
    /**
     * 总体状态
     */
    private HealthStatus status;
    
    /**
     * 各业务域健康度
     */
    private Map<String, DomainHealth> domains;
    
    /**
     * 预警列表
     */
    private List<Alert> alerts;
    
    /**
     * AI洞察列表
     */
    private List<AiInsight> aiInsights;
    
    /**
     * 健康度状态枚举
     */
    public enum HealthStatus {
        HEALTHY("健康"),
        AT_RISK("有风险"),
        CRITICAL("严重");
        
        private final String description;
        
        HealthStatus(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    /**
     * 业务域健康度
     */
    @Data
    @Accessors(chain = true)
    public static class DomainHealth {
        
        /**
         * 评分
         */
        private BigDecimal score;
        
        /**
         * 状态
         */
        private HealthStatus status;
        
        /**
         * 关键指标
         */
        private Map<String, KeyMetric> keyMetrics;
    }
    
    /**
     * 关键指标
     */
    @Data
    @Accessors(chain = true)
    public static class KeyMetric {
        
        /**
         * 当前值
         */
        private Object value;
        
        /**
         * 趋势
         */
        private Trend trend;
        
        /**
         * 趋势率
         */
        private BigDecimal trendRate;
        
        /**
         * 预测值
         */
        private Object forecast;
        
        /**
         * 预警级别
         */
        private AlertLevel alertLevel;
        
        /**
         * 基准值
         */
        private Object benchmark;
        
        /**
         * 阈值
         */
        private Object threshold;
        
        /**
         * 目标值
         */
        private Object target;
        
        /**
         * 最优范围
         */
        private List<Integer> optimalRange;
        
        /**
         * 转化率
         */
        private BigDecimal conversionRate;
        
        /**
         * 销售周期
         */
        private Integer salesCycle;
        
        /**
         * 关键角色
         */
        private List<String> criticalRoles;
    }
    
    /**
     * 预警
     */
    @Data
    @Accessors(chain = true)
    public static class Alert {
        
        /**
         * 预警ID
         */
        private String id;
        
        /**
         * 业务域
         */
        private String domain;
        
        /**
         * 预警类型
         */
        private String type;
        
        /**
         * 预警级别
         */
        private AlertLevel level;
        
        /**
         * 标题
         */
        private String title;
        
        /**
         * 描述
         */
        private String description;
        
        /**
         * 影响评分
         */
        private Integer impactScore;
        
        /**
         * 建议措施
         */
        private List<String> recommendedActions;
        
        /**
         * 受影响角色
         */
        private List<String> affectedRoles;
        
        /**
         * 时间范围
         */
        private String timeframe;
        
        /**
         * 置信度
         */
        private BigDecimal confidence;
    }
    
    /**
     * AI洞察
     */
    @Data
    @Accessors(chain = true)
    public static class AiInsight {
        
        /**
         * 洞察ID
         */
        private String id;
        
        /**
         * 标题
         */
        private String title;
        
        /**
         * 描述
         */
        private String description;
        
        /**
         * 置信度
         */
        private BigDecimal confidence;
        
        /**
         * 潜在影响
         */
        private BigDecimal potentialImpact;
        
        /**
         * 实施复杂度
         */
        private ImplementationComplexity implementationComplexity;
    }
    
    /**
     * 趋势枚举
     */
    public enum Trend {
        UP("上升"),
        DOWN("下降"),
        STABLE("稳定");
        
        private final String description;
        
        Trend(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    /**
     * 预警级别枚举
     */
    public enum AlertLevel {
        INFO("信息"),
        WARNING("警告"),
        CRITICAL("严重");
        
        private final String description;
        
        AlertLevel(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    /**
     * 实施复杂度枚举
     */
    public enum ImplementationComplexity {
        LOW("低"),
        MEDIUM("中"),
        HIGH("高");
        
        private final String description;
        
        ImplementationComplexity(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
}