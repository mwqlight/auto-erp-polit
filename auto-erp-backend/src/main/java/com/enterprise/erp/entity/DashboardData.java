package com.enterprise.erp.entity;

import lombok.Data;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 仪表盘数据实体
 */
@Data
@Entity
@Table(name = "dashboard_data")
public class DashboardData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "data_type", nullable = false, length = 50)
    private String dataType; // 数据类型：sales, inventory, finance, employee
    
    @Column(name = "period_type", nullable = false, length = 20)
    private String periodType; // 周期类型：daily, weekly, monthly, yearly
    
    @Column(name = "period_value", nullable = false, length = 20)
    private String periodValue; // 周期值：2024-01, 2024-W01, 2024-01-01
    
    @Column(name = "metric_name", nullable = false, length = 100)
    private String metricName; // 指标名称：total_sales, profit, inventory_count
    
    @Column(name = "metric_value", precision = 15, scale = 2)
    private BigDecimal metricValue; // 指标值
    
    @Column(name = "string_value", length = 500)
    private String stringValue; // 字符串值（用于存储JSON等）
    
    @Column(name = "int_value")
    private Integer intValue; // 整数值
    
    @Column(name = "description", length = 500)
    private String description; // 描述信息
    
    @Column(name = "create_time", nullable = false)
    private LocalDateTime createTime;
    
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}