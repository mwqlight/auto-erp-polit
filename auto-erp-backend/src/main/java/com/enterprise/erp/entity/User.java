package com.enterprise.erp.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * 用户实体类
 * 
 * @author Auto ERP Team
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "sys_user")
public class User extends BaseEntity {

    /**
     * 用户名
     */
    @Column(name = "username", unique = true, nullable = false, length = 50)
    private String username;

    /**
     * 密码
     */
    @Column(name = "password", nullable = false, length = 100)
    private String password;

    /**
     * 邮箱
     */
    @Column(name = "email", unique = true, length = 100)
    private String email;

    /**
     * 手机号
     */
    @Column(name = "phone", unique = true, length = 20)
    private String phone;

    /**
     * 真实姓名
     */
    @Column(name = "real_name", length = 50)
    private String realName;

    /**
     * 昵称
     */
    @Column(name = "nickname", length = 50)
    private String nickname;

    /**
     * 头像
     */
    @Column(name = "avatar", length = 200)
    private String avatar;

    /**
     * 性别 (0-未知, 1-男, 2-女)
     */
    @Column(name = "gender")
    private Integer gender = 0;

    /**
     * 用户状态 (0-禁用, 1-启用)
     */
    @Column(name = "status")
    private Integer status = 1;

    /**
     * 最后登录时间
     */
    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;

    /**
     * 最后登录IP
     */
    @Column(name = "last_login_ip", length = 50)
    private String lastLoginIp;

    /**
     * 部门ID
     */
    @Column(name = "department_id")
    private Long departmentId;

    /**
     * 职位
     */
    @Column(name = "position", length = 50)
    private String position;

    /**
     * 用户类型 (0-普通用户, 1-管理员, 2-超级管理员)
     */
    @Column(name = "user_type")
    private Integer userType = 0;

    /**
     * 用户角色 (JSON格式存储角色ID列表)
     */
    @Column(name = "role_ids", length = 500)
    private String roleIds;

    /**
     * 用户权限 (JSON格式存储权限列表)
     */
    @Column(name = "permissions", columnDefinition = "text")
    private String permissions;

    /**
     * 扩展字段
     */
    @Column(name = "extend_info", columnDefinition = "text")
    private String extendInfo;
}