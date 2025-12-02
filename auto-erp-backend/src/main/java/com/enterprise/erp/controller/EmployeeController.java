package com.enterprise.erp.controller;

import com.enterprise.erp.entity.Employee;
import com.enterprise.erp.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 员工管理控制器
 */
@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
@Slf4j
public class EmployeeController {
    
    private final EmployeeService employeeService;
    
    /**
     * 创建员工
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createEmployee(@RequestBody Employee employee) {
        try {
            Employee savedEmployee = employeeService.createEmployee(employee);
            return ResponseEntity.ok(createSuccessResponse("员工创建成功", savedEmployee));
        } catch (Exception e) {
            log.error("创建员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 更新员工信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateEmployee(
            @PathVariable Long id, 
            @RequestBody Employee employee) {
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employee);
            return ResponseEntity.ok(createSuccessResponse("员工更新成功", updatedEmployee));
        } catch (Exception e) {
            log.error("更新员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 删除员工
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok(createSuccessResponse("员工删除成功", null));
        } catch (Exception e) {
            log.error("删除员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 根据ID查询员工
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable Long id) {
        try {
            Employee employee = employeeService.getEmployeeById(id);
            return ResponseEntity.ok(createSuccessResponse("查询成功", employee));
        } catch (Exception e) {
            log.error("查询员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 分页查询员工列表
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort) {
        try {
            Pageable pageable = PageRequest.of(page, size, Sort.by(sort).descending());
            Page<Employee> employeePage = employeeService.getEmployees(pageable);
            
            Map<String, Object> response = new HashMap<>();
            response.put("code", 200);
            response.put("message", "查询成功");
            response.put("data", employeePage.getContent());
            response.put("total", employeePage.getTotalElements());
            response.put("page", page);
            response.put("size", size);
            response.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("查询员工列表失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 根据部门ID查询员工列表
     */
    @GetMapping("/department/{departmentId}")
    public ResponseEntity<Map<String, Object>> getEmployeesByDepartmentId(@PathVariable Long departmentId) {
        try {
            List<Employee> employees = employeeService.getEmployeesByDepartmentId(departmentId);
            return ResponseEntity.ok(createSuccessResponse("查询成功", employees));
        } catch (Exception e) {
            log.error("查询部门员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 根据状态查询员工列表
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getEmployeesByStatus(@PathVariable String status) {
        try {
            List<Employee> employees = employeeService.getEmployeesByStatus(status);
            return ResponseEntity.ok(createSuccessResponse("查询成功", employees));
        } catch (Exception e) {
            log.error("查询状态员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 根据姓名搜索员工
     */
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchEmployeesByName(@RequestParam String name) {
        try {
            List<Employee> employees = employeeService.searchEmployeesByName(name);
            return ResponseEntity.ok(createSuccessResponse("搜索成功", employees));
        } catch (Exception e) {
            log.error("搜索员工失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 检查员工编号是否存在
     */
    @GetMapping("/check-employee-number")
    public ResponseEntity<Map<String, Object>> checkEmployeeNumberExists(@RequestParam String employeeNumber) {
        try {
            boolean exists = employeeService.existsByEmployeeNumber(employeeNumber);
            Map<String, Object> result = new HashMap<>();
            result.put("exists", exists);
            result.put("available", !exists);
            return ResponseEntity.ok(createSuccessResponse("检查成功", result));
        } catch (Exception e) {
            log.error("检查员工编号失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 员工离职
     */
    @PostMapping("/{id}/resign")
    public ResponseEntity<Map<String, Object>> resignEmployee(
            @PathVariable Long id, 
            @RequestBody Map<String, String> request) {
        try {
            String resignReason = request.get("resignReason");
            Employee resignedEmployee = employeeService.resignEmployee(id, resignReason);
            return ResponseEntity.ok(createSuccessResponse("员工离职成功", resignedEmployee));
        } catch (Exception e) {
            log.error("员工离职失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 创建成功响应
     */
    private Map<String, Object> createSuccessResponse(String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 200);
        response.put("message", message);
        response.put("data", data);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
    
    /**
     * 创建错误响应
     */
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("code", 400);
        response.put("message", message);
        response.put("data", null);
        response.put("timestamp", System.currentTimeMillis());
        return response;
    }
}