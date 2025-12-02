package com.enterprise.erp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 客户实体
 * 企业销售和客户关系管理的核心实体
 */
@Entity
@Table(name = "erp_customer")
@Data
@EqualsAndHashCode(callSuper = true)
public class Customer extends BaseEntity {
    
    /**
     * 客户编码
     */
    @Column(nullable = false, unique = true, length = 50)
    private String customerCode;
    
    /**
     * 客户名称
     */
    @Column(nullable = false, length = 200)
    private String name;
    
    /**
     * 客户类型：1-个人客户，2-企业客户，3-政府机构
     */
    @Column(nullable = false)
    private Integer customerType = 1;
    
    /**
     * 联系人姓名
     */
    @Column(length = 50)
    private String contactPerson;
    
    /**
     * 联系电话
     */
    @Column(length = 20)
    private String phone;
    
    /**
     * 联系邮箱
     */
    @Column(length = 100)
    private String email;
    
    /**
     * 客户地址
     */
    @Column(length = 500)
    private String address;
    
    /**
     * 客户等级：1-普通，2-重要，3-核心
     */
    @Column(nullable = false)
    private Integer customerLevel = 1;
    
    /**
     * 信用额度
     */
    @Column(precision = 10, scale = 2)
    private Double creditLimit;
    
    /**
     * 当前欠款
     */
    @Column(precision = 10, scale = 2)
    private Double currentDebt = 0.0;
    
    /**
     * 客户状态：0-禁用，1-启用
     */
    @Column(nullable = false)
    private Integer status = 1;
    
    /**
     * 客户来源
     */
    @Column(length = 100)
    private String source;
    
    /**
     * 客户行业
     */
    @Column(length = 100)
    private String industry;
    
    /**
     * 客户备注
     */
    @Column(length = 1000)
    private String remark;
    
    /**
     * 负责销售员
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salesman_id")
    private User salesman;
    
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