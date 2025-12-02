package com.enterprise.erp.service;

import com.enterprise.erp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 用户服务接口
 * 
 * @author Auto ERP Team
 */
public interface UserService {

    /**
     * 根据ID获取用户
     */
    User getUserById(Long id);

    /**
     * 根据用户名获取用户
     */
    User getUserByUsername(String username);

    /**
     * 获取所有用户列表
     */
    List<User> getAllUsers();

    /**
     * 分页获取用户列表
     */
    Page<User> getUsersByPage(Pageable pageable);

    /**
     * 创建用户
     */
    User createUser(User user);

    /**
     * 更新用户
     */
    User updateUser(User user);

    /**
     * 删除用户
     */
    void deleteUser(Long id);

    /**
     * 批量删除用户
     */
    void batchDeleteUsers(List<Long> ids);

    /**
     * 检查用户名是否已存在
     */
    boolean isUsernameExists(String username);

    /**
     * 检查邮箱是否已存在
     */
    boolean isEmailExists(String email);

    /**
     * 检查手机号是否已存在
     */
    boolean isPhoneExists(String phone);

    /**
     * 根据部门ID获取用户列表
     */
    List<User> getUsersByDepartmentId(Long departmentId);

    /**
     * 根据用户类型获取用户列表
     */
    List<User> getUsersByUserType(Integer userType);

    /**
     * 统计活跃用户数量
     */
    long countActiveUsers();

    /**
     * 更新用户最后登录信息
     */
    void updateLastLoginInfo(Long userId, String loginIp);

    /**
     * 修改用户密码
     */
    boolean changePassword(Long userId, String oldPassword, String newPassword);

    /**
     * 重置用户密码
     */
    boolean resetPassword(Long userId, String newPassword);

    /**
     * 更新用户状态
     */
    boolean updateUserStatus(Long userId, Integer status);
}