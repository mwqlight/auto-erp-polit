package com.enterprise.erp.repository;

import com.enterprise.erp.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 员工数据访问层
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    /**
     * 根据员工编号查询员工
     */
    Optional<Employee> findByEmployeeNo(String employeeNo);
    
    /**
     * 根据部门ID查询员工列表
     */
    List<Employee> findByDepartmentId(Long departmentId);
    
    /**
     * 根据员工状态查询员工列表
     */
    List<Employee> findByStatus(Integer status);
    
    /**
     * 根据姓名模糊查询员工
     */
    List<Employee> findByNameContaining(String name);
    
    /**
     * 根据职位查询员工列表
     */
    List<Employee> findByPosition(String position);
    
    /**
     * 检查员工编号是否存在
     */
    boolean existsByEmployeeNo(String employeeNo);
    
    /**
     * 查询部门下的在职员工数量
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :departmentId AND e.status = 1")
    long countActiveEmployeesByDepartment(@Param("departmentId") Long departmentId);
    
    /**
     * 查询所有在职员工
     */
    @Query("SELECT e FROM Employee e WHERE e.status = 1 ORDER BY e.department.id, e.position")
    List<Employee> findAllActiveEmployees();
}