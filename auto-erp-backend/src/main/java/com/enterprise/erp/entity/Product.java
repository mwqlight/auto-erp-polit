package com.enterprise.erp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 产品实体
 * 企业库存和销售管理的核心实体
 */
@Entity
@Table(name = "erp_product")
@Data
@EqualsAndHashCode(callSuper = true)
public class Product extends BaseEntity {
    
    /**
     * 产品编码
     */
    @Column(nullable = false, unique = true, length = 50)
    private String productCode;
    
    /**
     * 产品名称
     */
    @Column(nullable = false, length = 200)
    private String name;
    
    /**
     * 产品分类
     */
    @Column(nullable = false, length = 100)
    private String category;
    
    /**
     * 产品规格
     */
    @Column(length = 200)
    private String specification;
    
    /**
     * 产品型号
     */
    @Column(length = 100)
    private String model;
    
    /**
     * 产品品牌
     */
    @Column(length = 100)
    private String brand;
    
    /**
     * 计量单位
     */
    @Column(nullable = false, length = 20)
    private String unit = "个";
    
    /**
     * 采购价格
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal purchasePrice;
    
    /**
     * 销售价格
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal salePrice;
    
    /**
     * 成本价格
     */
    @Column(precision = 10, scale = 2)
    private BigDecimal costPrice;
    
    /**
     * 安全库存
     */
    @Column(nullable = false)
    private Integer safetyStock = 0;
    
    /**
     * 当前库存
     */
    @Column(nullable = false)
    private Integer currentStock = 0;
    
    /**
     * 产品状态：0-停用，1-启用
     */
    @Column(nullable = false)
    private Integer status = 1;
    
    /**
     * 产品描述
     */
    @Column(length = 1000)
    private String description;
    
    /**
     * 产品图片URL
     */
    @Column(length = 500)
    private String imageUrl;
    
    /**
     * 供应商信息
     */
    @Column(length = 200)
    private String supplier;
    
    /**
     * 保质期（天）
     */
    private Integer shelfLife;
    
    /**
     * 创建时间
     */
    @Column(nullable = false, updatable = false)
    private LocalDateTime createTime = LocalDateTime.now();
    
    /**
     * 更新时间
     */
    @Column(nullable = false)
    private LocalDateTime updateTime = LocalDateTime.now();
}