package com.enterprise.erp.controller;

import com.enterprise.erp.service.DashboardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 仪表盘数据控制器
 */
@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
@Slf4j
public class DashboardController {
    
    private final DashboardService dashboardService;
    
    /**
     * 获取销售数据统计
     */
    @GetMapping("/sales-statistics")
    public ResponseEntity<Map<String, Object>> getSalesStatistics(
            @RequestParam(defaultValue = "monthly") String periodType,
            @RequestParam(required = false) String periodValue) {
        try {
            Map<String, Object> data = dashboardService.getSalesStatistics(periodType, periodValue);
            return ResponseEntity.ok(createSuccessResponse("获取销售统计成功", data));
        } catch (Exception e) {
            log.error("获取销售统计失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取库存数据统计
     */
    @GetMapping("/inventory-statistics")
    public ResponseEntity<Map<String, Object>> getInventoryStatistics() {
        try {
            Map<String, Object> data = dashboardService.getInventoryStatistics();
            return ResponseEntity.ok(createSuccessResponse("获取库存统计成功", data));
        } catch (Exception e) {
            log.error("获取库存统计失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取财务数据统计
     */
    @GetMapping("/financial-statistics")
    public ResponseEntity<Map<String, Object>> getFinancialStatistics(
            @RequestParam(defaultValue = "monthly") String periodType,
            @RequestParam(required = false) String periodValue) {
        try {
            Map<String, Object> data = dashboardService.getFinancialStatistics(periodType, periodValue);
            return ResponseEntity.ok(createSuccessResponse("获取财务统计成功", data));
        } catch (Exception e) {
            log.error("获取财务统计失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取员工数据统计
     */
    @GetMapping("/employee-statistics")
    public ResponseEntity<Map<String, Object>> getEmployeeStatistics() {
        try {
            Map<String, Object> data = dashboardService.getEmployeeStatistics();
            return ResponseEntity.ok(createSuccessResponse("获取员工统计成功", data));
        } catch (Exception e) {
            log.error("获取员工统计失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取销售趋势数据
     */
    @GetMapping("/sales-trend")
    public ResponseEntity<Map<String, Object>> getSalesTrend(
            @RequestParam(defaultValue = "monthly") String periodType,
            @RequestParam(defaultValue = "6") int dataPoints) {
        try {
            Map<String, Object> data = dashboardService.getSalesTrend(periodType, dataPoints);
            return ResponseEntity.ok(createSuccessResponse("获取销售趋势成功", data));
        } catch (Exception e) {
            log.error("获取销售趋势失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取库存预警数据
     */
    @GetMapping("/inventory-alerts")
    public ResponseEntity<Map<String, Object>> getInventoryAlerts() {
        try {
            Map<String, Object> data = dashboardService.getInventoryAlerts();
            return ResponseEntity.ok(createSuccessResponse("获取库存预警成功", data));
        } catch (Exception e) {
            log.error("获取库存预警失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取KPI指标数据
     */
    @GetMapping("/kpi-metrics")
    public ResponseEntity<Map<String, Object>> getKPIMetrics() {
        try {
            Map<String, Object> data = dashboardService.getKPIMetrics();
            return ResponseEntity.ok(createSuccessResponse("获取KPI指标成功", data));
        } catch (Exception e) {
            log.error("获取KPI指标失败: {}", e.getMessage());
            return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
        }
    }
    
    /**
     * 获取综合仪表盘数据
     */
    @GetMapping("/overview")
    public ResponseEntity<Map<String, Object>> getDashboardOverview() {
        try {
            Map<String, Object> overview = new HashMap<>();
            
            // 获取各类统计数据
            overview.put("sales", dashboardService.getSalesStatistics("monthly", null));
            overview.put("inventory", dashboardService.getInventoryStatistics());
            overview.put("finance", dashboardService.getFinancialStatistics("monthly", null));
            overview.put("employee", dashboardService.getEmployeeStatistics());
            overview.put("trend", dashboardService.getSalesTrend("monthly", 6));
            overview.put("alerts", dashboardService.getInventoryAlerts());
            overview.put("kpi", dashboardService.getKPIMetrics());
            
            return ResponseEntity.ok(createSuccessResponse("获取仪表盘概览成功", overview));
        } catch (Exception e) {
            log.error("获取仪表盘概览失败: {}", e.getMessage());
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