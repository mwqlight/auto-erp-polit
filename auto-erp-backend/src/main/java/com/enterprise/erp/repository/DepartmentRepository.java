package com.enterprise.erp.repository;

import com.enterprise.erp.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 部门数据访问层
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
    /**
     * 根据部门编码查询部门
     */
    Optional<Department> findByCode(String code);
    
    /**
     * 根据部门名称查询部门
     */
    Optional<Department> findByName(String name);
    
    /**
     * 查询所有顶级部门（无父部门的部门）
     */
    List<Department> findByParentIsNull();
    
    /**
     * 根据父部门ID查询子部门
     */
    List<Department> findByParentId(Long parentId);
    
    /**
     * 根据状态查询部门列表
     */
    List<Department> findByStatus(Integer status);
    
    /**
     * 检查部门编码是否存在
     */
    boolean existsByCode(String code);
    
    /**
     * 检查部门名称是否存在
     */
    boolean existsByName(String name);
    
    /**
     * 查询部门树形结构
     */
    @Query("SELECT d FROM Department d WHERE d.parent IS NULL ORDER BY d.sortOrder ASC")
    List<Department> findDepartmentTree();
}