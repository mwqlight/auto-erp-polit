package com.enterprise.erp.repository;

import com.enterprise.erp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 用户数据访问接口
 * 
 * @author Auto ERP Team
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long>, JpaSpecificationExecutor<User> {

    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsername(String username);

    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmail(String email);

    /**
     * 根据手机号查找用户
     */
    Optional<User> findByPhone(String phone);

    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);

    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);

    /**
     * 检查手机号是否存在
     */
    boolean existsByPhone(String phone);

    /**
     * 根据状态查找用户列表
     */
    List<User> findByStatus(Integer status);

    /**
     * 根据部门ID查找用户列表
     */
    List<User> findByDepartmentId(Long departmentId);

    /**
     * 根据用户类型查找用户列表
     */
    List<User> findByUserType(Integer userType);

    /**
     * 统计用户数量
     */
    @Query("SELECT COUNT(u) FROM User u WHERE u.deleted = 0")
    long countActiveUsers();

    /**
     * 根据角色ID查找用户列表
     */
    @Query("SELECT u FROM User u WHERE u.deleted = 0 AND u.roleIds LIKE %:roleId%")
    List<User> findByRoleId(@Param("roleId") String roleId);

    /**
     * 根据用户名或邮箱或手机号查找用户
     */
    @Query("SELECT u FROM User u WHERE u.deleted = 0 AND (u.username = :account OR u.email = :account OR u.phone = :account)")
    Optional<User> findByAccount(@Param("account") String account);
}