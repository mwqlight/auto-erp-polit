package com.enterprise.erp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 部门实体
 * 企业组织架构的核心组成部分
 */
@Entity
@Table(name = "erp_department")
@Data
@EqualsAndHashCode(callSuper = true)
public class Department extends BaseEntity {
    
    /**
     * 部门名称
     */
    @Column(nullable = false, length = 100)
    private String name;
    
    /**
     * 部门编码
     */
    @Column(nullable = false, unique = true, length = 50)
    private String code;
    
    /**
     * 部门描述
     */
    @Column(length = 500)
    private String description;
    
    /**
     * 上级部门
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private Department parent;
    
    /**
     * 子部门列表
     */
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL)
    private List<Department> children;
    
    /**
     * 部门负责人
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private User manager;
    
    /**
     * 部门状态：0-禁用，1-启用
     */
    @Column(nullable = false)
    private Integer status = 1;
    
    /**
     * 排序号
     */
    @Column(nullable = false)
    private Integer sortOrder = 0;
    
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