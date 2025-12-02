package com.enterprise.erp.service;

import com.enterprise.erp.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 员工服务接口
 */
public interface EmployeeService {
    
    /**
     * 创建员工
     */
    Employee createEmployee(Employee employee);
    
    /**
     * 更新员工信息
     */
    Employee updateEmployee(Long id, Employee employee);
    
    /**
     * 删除员工
     */
    void deleteEmployee(Long id);
    
    /**
     * 根据ID查询员工
     */
    Employee getEmployeeById(Long id);
    
    /**
     * 根据员工编号查询员工
     */
    Employee getEmployeeByEmployeeNumber(String employeeNumber);
    
    /**
     * 分页查询员工列表
     */
    Page<Employee> getEmployees(Pageable pageable);
    
    /**
     * 根据部门ID查询员工列表
     */
    List<Employee> getEmployeesByDepartmentId(Long departmentId);
    
    /**
     * 根据状态查询员工列表
     */
    List<Employee> getEmployeesByStatus(String status);
    
    /**
     * 根据姓名模糊查询员工
     */
    List<Employee> searchEmployeesByName(String name);
    
    /**
     * 检查员工编号是否存在
     */
    boolean existsByEmployeeNumber(String employeeNumber);
    
    /**
     * 获取部门在职员工数量
     */
    long countByDepartmentIdAndStatus(Long departmentId, String status);
    
    /**
     * 员工离职
     */
    Employee resignEmployee(Long id, String resignReason);
}