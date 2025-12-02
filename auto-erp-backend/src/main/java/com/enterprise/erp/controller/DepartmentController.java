package com.enterprise.erp.controller;

import com.enterprise.erp.entity.Department;
import com.enterprise.erp.service.DepartmentService;
import com.enterprise.erp.util.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 部门控制器
 * 提供部门管理的RESTful API接口
 */
@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    
    private final DepartmentService departmentService;
    
    /**
     * 创建部门
     */
    @PostMapping
    public Result<Department> createDepartment(@RequestBody Department department) {
        Department createdDepartment = departmentService.createDepartment(department);
        return Result.success(createdDepartment);
    }
    
    /**
     * 更新部门信息
     */
    @PutMapping("/{id}")
    public Result<Department> updateDepartment(@PathVariable Long id, @RequestBody Department department) {
        Department updatedDepartment = departmentService.updateDepartment(id, department);
        return Result.success(updatedDepartment);
    }
    
    /**
     * 删除部门
     */
    @DeleteMapping("/{id}")
    public Result<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return Result.success();
    }
    
    /**
     * 根据ID查询部门
     */
    @GetMapping("/{id}")
    public Result<Department> getDepartmentById(@PathVariable Long id) {
        Department department = departmentService.getDepartmentById(id);
        return Result.success(department);
    }
    
    /**
     * 根据编码查询部门
     */
    @GetMapping("/code/{code}")
    public Result<Department> getDepartmentByCode(@PathVariable String code) {
        Department department = departmentService.getDepartmentByCode(code);
        return Result.success(department);
    }
    
    /**
     * 查询所有部门列表
     */
    @GetMapping
    public Result<List<Department>> getAllDepartments() {
        List<Department> departments = departmentService.getAllDepartments();
        return Result.success(departments);
    }
    
    /**
     * 查询部门树形结构
     */
    @GetMapping("/tree")
    public Result<List<Department>> getDepartmentTree() {
        List<Department> departmentTree = departmentService.getDepartmentTree();
        return Result.success(departmentTree);
    }
    
    /**
     * 查询子部门列表
     */
    @GetMapping("/{parentId}/children")
    public Result<List<Department>> getChildrenDepartments(@PathVariable Long parentId) {
        List<Department> children = departmentService.getChildrenDepartments(parentId);
        return Result.success(children);
    }
    
    /**
     * 设置部门负责人
     */
    @PutMapping("/{departmentId}/manager/{managerId}")
    public Result<Void> setDepartmentManager(@PathVariable Long departmentId, @PathVariable Long managerId) {
        departmentService.setDepartmentManager(departmentId, managerId);
        return Result.success();
    }
    
    /**
     * 检查部门编码是否可用
     */
    @GetMapping("/check-code")
    public Result<Boolean> checkDepartmentCode(@RequestParam String code, 
                                              @RequestParam(required = false) Long excludeId) {
        boolean available = departmentService.isDepartmentCodeAvailable(code, excludeId);
        return Result.success(available);
    }
    
    /**
     * 检查部门名称是否可用
     */
    @GetMapping("/check-name")
    public Result<Boolean> checkDepartmentName(@RequestParam String name, 
                                              @RequestParam(required = false) Long excludeId) {
        boolean available = departmentService.isDepartmentNameAvailable(name, excludeId);
        return Result.success(available);
    }
}