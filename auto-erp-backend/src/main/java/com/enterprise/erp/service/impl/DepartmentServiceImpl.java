package com.enterprise.erp.service.impl;

import com.enterprise.erp.entity.Department;
import com.enterprise.erp.entity.User;
import com.enterprise.erp.exception.BusinessException;
import com.enterprise.erp.repository.DepartmentRepository;
import com.enterprise.erp.repository.UserRepository;
import com.enterprise.erp.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 部门服务实现类
 */
@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {
    
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    
    @Override
    @Transactional
    public Department createDepartment(Department department) {
        // 检查部门编码是否已存在
        if (departmentRepository.existsByCode(department.getCode())) {
            throw new BusinessException("部门编码已存在");
        }
        
        // 检查部门名称是否已存在
        if (departmentRepository.existsByName(department.getName())) {
            throw new BusinessException("部门名称已存在");
        }
        
        // 设置创建时间和更新时间
        department.setCreateTime(LocalDateTime.now());
        department.setUpdateTime(LocalDateTime.now());
        
        return departmentRepository.save(department);
    }
    
    @Override
    @Transactional
    public Department updateDepartment(Long id, Department department) {
        Department existingDepartment = getDepartmentById(id);
        
        // 检查部门编码是否可用（排除当前部门）
        if (!department.getCode().equals(existingDepartment.getCode()) && 
            departmentRepository.existsByCode(department.getCode())) {
            throw new BusinessException("部门编码已存在");
        }
        
        // 检查部门名称是否可用（排除当前部门）
        if (!department.getName().equals(existingDepartment.getName()) && 
            departmentRepository.existsByName(department.getName())) {
            throw new BusinessException("部门名称已存在");
        }
        
        // 更新部门信息
        existingDepartment.setName(department.getName());
        existingDepartment.setCode(department.getCode());
        existingDepartment.setDescription(department.getDescription());
        existingDepartment.setParent(department.getParent());
        existingDepartment.setStatus(department.getStatus());
        existingDepartment.setSortOrder(department.getSortOrder());
        existingDepartment.setUpdateTime(LocalDateTime.now());
        
        return departmentRepository.save(existingDepartment);
    }
    
    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        
        // 检查部门是否有子部门
        if (!department.getChildren().isEmpty()) {
            throw new BusinessException("该部门下存在子部门，无法删除");
        }
        
        // 检查部门是否有员工
        // 这里需要实现员工数量检查逻辑
        
        departmentRepository.delete(department);
    }
    
    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new BusinessException("部门不存在"));
    }
    
    @Override
    public Department getDepartmentByCode(String code) {
        return departmentRepository.findByCode(code)
                .orElseThrow(() -> new BusinessException("部门不存在"));
    }
    
    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
    
    @Override
    public List<Department> getDepartmentTree() {
        return departmentRepository.findDepartmentTree();
    }
    
    @Override
    public List<Department> getChildrenDepartments(Long parentId) {
        return departmentRepository.findByParentId(parentId);
    }
    
    @Override
    @Transactional
    public void setDepartmentManager(Long departmentId, Long managerId) {
        Department department = getDepartmentById(departmentId);
        User manager = userRepository.findById(managerId)
                .orElseThrow(() -> new BusinessException("用户不存在"));
        
        department.setManager(manager);
        department.setUpdateTime(LocalDateTime.now());
        departmentRepository.save(department);
    }
    
    @Override
    public boolean isDepartmentCodeAvailable(String code, Long excludeId) {
        Optional<Department> department = departmentRepository.findByCode(code);
        return department.isEmpty() || department.get().getId().equals(excludeId);
    }
    
    @Override
    public boolean isDepartmentNameAvailable(String name, Long excludeId) {
        Optional<Department> department = departmentRepository.findByName(name);
        return department.isEmpty() || department.get().getId().equals(excludeId);
    }
}