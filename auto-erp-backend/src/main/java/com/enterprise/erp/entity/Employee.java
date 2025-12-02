package com.enterprise.erp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 员工实体
 * 企业人力资源管理的核心实体
 */
@Entity
@Table(name = "erp_employee")
@Data
@EqualsAndHashCode(callSuper = true)
public class Employee extends BaseEntity {
    
    /**
     * 员工编号
     */
    @Column(nullable = false, unique = true, length = 50)
    private String employeeNo;
    
    /**
     * 员工姓名
     */
    @Column(nullable = false, length = 50)
    private String name;
    
    /**
     * 性别：0-未知，1-男，2-女
     */
    @Column(nullable = false)
    private Integer gender = 0;
    
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    
    /**
     * 身份证号
     */
    @Column(length = 18)
    private String idCard;
    
    /**
     * 手机号码
     */
    @Column(length = 20)
    private String phone;
    
    /**
     * 邮箱地址
     */
    @Column(length = 100)
    private String email;
    
    /**
     * 所属部门
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
    
    /**
     * 职位
     */
    @Column(nullable = false, length = 100)
    private String position;
    
    /**
     * 入职日期
     */
    @Column(nullable = false)
    private LocalDate hireDate;
    
    /**
     * 离职日期
     */
    private LocalDate leaveDate;
    
    /**
     * 员工状态：0-离职，1-在职，2-休假，3-停薪留职
     */
    @Column(nullable = false)
    private Integer status = 1;
    
    /**
     * 基本工资
     */
    @Column(precision = 10, scale = 2)
    private Double baseSalary;
    
    /**
     * 紧急联系人
     */
    @Column(length = 50)
    private String emergencyContact;
    
    /**
     * 紧急联系电话
     */
    @Column(length = 20)
    private String emergencyPhone;
    
    /**
     * 家庭住址
     */
    @Column(length = 200)
    private String address;
    
    /**
     * 备注信息
     */
    @Column(length = 500)
    private String remark;
    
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