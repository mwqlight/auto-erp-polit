package com.enterprise.erp.service;

import com.enterprise.erp.entity.Department;
import com.enterprise.erp.entity.User;

import java.util.List;

/**
 * 部门服务接口
 */
public interface DepartmentService {
    
    /**
     * 创建部门
     */
    Department createDepartment(Department department);
    
    /**
     * 更新部门信息
     */
    Department updateDepartment(Long id, Department department);
    
    /**
     * 删除部门
     */
    void deleteDepartment(Long id);
    
    /**
     * 根据ID查询部门
     */
    Department getDepartmentById(Long id);
    
    /**
     * 根据编码查询部门
     */
    Department getDepartmentByCode(String code);
    
    /**
     * 查询所有部门列表
     */
    List<Department> getAllDepartments();
    
    /**
     * 查询部门树形结构
     */
    List<Department> getDepartmentTree();
    
    /**
     * 根据父部门ID查询子部门
     */
    List<Department> getChildrenDepartments(Long parentId);
    
    /**
     * 设置部门负责人
     */
    void setDepartmentManager(Long departmentId, Long managerId);
    
    /**
     * 检查部门编码是否可用
     */
    boolean isDepartmentCodeAvailable(String code, Long excludeId);
    
    /**
     * 检查部门名称是否可用
     */
    boolean isDepartmentNameAvailable(String name, Long excludeId);
}