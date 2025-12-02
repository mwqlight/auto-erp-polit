package com.enterprise.erp.service.impl;

import com.enterprise.erp.entity.Department;
import com.enterprise.erp.entity.Employee;
import com.enterprise.erp.repository.DepartmentRepository;
import com.enterprise.erp.repository.EmployeeRepository;
import com.enterprise.erp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 员工服务实现类
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    
    @Override
    @Transactional
    public Employee createEmployee(Employee employee) {
        // 检查员工编号是否已存在
        if (employeeRepository.existsByEmployeeNumber(employee.getEmployeeNumber())) {
            throw new RuntimeException("员工编号已存在: " + employee.getEmployeeNumber());
        }
        
        // 验证部门是否存在
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Department department = departmentRepository.findById(employee.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("部门不存在: " + employee.getDepartment().getId()));
            employee.setDepartment(department);
        }
        
        // 设置默认状态为在职
        if (employee.getStatus() == null) {
            employee.setStatus("在职");
        }
        
        // 设置入职日期
        if (employee.getHireDate() == null) {
            employee.setHireDate(LocalDateTime.now());
        }
        
        Employee savedEmployee = employeeRepository.save(employee);
        log.info("创建员工成功: {} - {}", savedEmployee.getEmployeeNumber(), savedEmployee.getName());
        return savedEmployee;
    }
    
    @Override
    @Transactional
    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("员工不存在: " + id));
        
        // 检查员工编号是否被其他员工使用
        if (!existingEmployee.getEmployeeNumber().equals(employee.getEmployeeNumber()) && 
            employeeRepository.existsByEmployeeNumber(employee.getEmployeeNumber())) {
            throw new RuntimeException("员工编号已存在: " + employee.getEmployeeNumber());
        }
        
        // 验证部门是否存在
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Department department = departmentRepository.findById(employee.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("部门不存在: " + employee.getDepartment().getId()));
            existingEmployee.setDepartment(department);
        }
        
        // 更新基本信息
        existingEmployee.setEmployeeNumber(employee.getEmployeeNumber());
        existingEmployee.setName(employee.getName());
        existingEmployee.setGender(employee.getGender());
        existingEmployee.setBirthDate(employee.getBirthDate());
        existingEmployee.setIdCard(employee.getIdCard());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPosition(employee.getPosition());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setStatus(employee.getStatus());
        
        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        log.info("更新员工成功: {} - {}", updatedEmployee.getEmployeeNumber(), updatedEmployee.getName());
        return updatedEmployee;
    }
    
    @Override
    @Transactional
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("员工不存在: " + id));
        
        employeeRepository.delete(employee);
        log.info("删除员工成功: {} - {}", employee.getEmployeeNumber(), employee.getName());
    }
    
    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("员工不存在: " + id));
    }
    
    @Override
    public Employee getEmployeeByEmployeeNumber(String employeeNumber) {
        return employeeRepository.findByEmployeeNumber(employeeNumber)
                .orElseThrow(() -> new RuntimeException("员工不存在: " + employeeNumber));
    }
    
    @Override
    public Page<Employee> getEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }
    
    @Override
    public List<Employee> getEmployeesByDepartmentId(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }
    
    @Override
    public List<Employee> getEmployeesByStatus(String status) {
        return employeeRepository.findByStatus(status);
    }
    
    @Override
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }
    
    @Override
    public boolean existsByEmployeeNumber(String employeeNumber) {
        return employeeRepository.existsByEmployeeNumber(employeeNumber);
    }
    
    @Override
    public long countByDepartmentIdAndStatus(Long departmentId, String status) {
        return employeeRepository.countByDepartmentIdAndStatus(departmentId, status);
    }
    
    @Override
    @Transactional
    public Employee resignEmployee(Long id, String resignReason) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("员工不存在: " + id));
        
        employee.setStatus("离职");
        employee.setResignDate(LocalDateTime.now());
        employee.setResignReason(resignReason);
        
        Employee resignedEmployee = employeeRepository.save(employee);
        log.info("员工离职成功: {} - {}", resignedEmployee.getEmployeeNumber(), resignedEmployee.getName());
        return resignedEmployee;
    }
}