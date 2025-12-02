package com.enterprise.controller;

import com.enterprise.dto.request.InventoryOptimizationRequest;
import com.enterprise.dto.response.ApiResponse;
import com.enterprise.dto.response.InventoryOptimizationResponse;
import com.enterprise.service.AiInventoryOptimizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * AI库存优化控制器
 * 
 * @author Auto ERP Team
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/ai-inventory")
@RequiredArgsConstructor
@Validated
@Tag(name = "AI库存优化", description = "基于AI的智能库存优化和预测接口")
public class AiInventoryOptimizationController {

    private final AiInventoryOptimizationService aiInventoryOptimizationService;

    /**
     * 执行AI库存优化分析
     */
    @PostMapping("/optimize")
    @Operation(summary = "执行AI库存优化分析", description = "基于AI算法进行库存优化分析，生成优化建议")
    public ApiResponse<InventoryOptimizationResponse> optimizeInventory(
        @Valid @RequestBody InventoryOptimizationRequest request) {
        
        log.info("接收AI库存优化请求，SKU数量: {}, 优化目标: {}", 
                request.getSkus().size(), request.getOptimizationGoal());
        
        try {
            InventoryOptimizationResponse response = 
                aiInventoryOptimizationService.optimizeInventory(request);
            return ApiResponse.success(response);
        } catch (Exception e) {
            log.error("AI库存优化分析失败: {}", e.getMessage(), e);
            return ApiResponse.error("AI库存优化分析失败");
        }
    }

    /**
     * 获取产品需求预测
     */
    @GetMapping("/demand-forecast/{sku}")
    @Operation(summary = "获取产品需求预测", description = "基于历史数据和AI模型预测产品未来需求")
    public ApiResponse<Object> getDemandForecast(
        @Parameter(description = "产品SKU", required = true)
        @PathVariable String sku,
        
        @Parameter(description = "预测天数", example = "30")
        @RequestParam(defaultValue = "30") Integer days) {
        
        log.info("获取产品需求预测，SKU: {}, 天数: {}", sku, days);
        
        try {
            Object forecast = aiInventoryOptimizationService.getDemandForecast(sku, days);
            return ApiResponse.success(forecast);
        } catch (Exception e) {
            log.error("获取需求预测失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取需求预测失败");
        }
    }

    /**
     * 计算安全库存水平
     */
    @GetMapping("/safety-stock/{sku}")
    @Operation(summary = "计算安全库存水平", description = "基于服务水平目标计算安全库存水平")
    public ApiResponse<Object> calculateSafetyStock(
        @Parameter(description = "产品SKU", required = true)
        @PathVariable String sku,
        
        @Parameter(description = "服务水平目标（百分比）", example = "95.0")
        @RequestParam(defaultValue = "95.0") Double serviceLevel) {
        
        log.info("计算安全库存，SKU: {}, 服务水平: {}", sku, serviceLevel);
        
        try {
            Object safetyStock = aiInventoryOptimizationService.calculateSafetyStock(sku, serviceLevel);
            return ApiResponse.success(safetyStock);
        } catch (Exception e) {
            log.error("计算安全库存失败: {}", e.getMessage(), e);
            return ApiResponse.error("计算安全库存失败");
        }
    }

    /**
     * 计算经济订货批量
     */
    @GetMapping("/eoq/{sku}")
    @Operation(summary = "计算经济订货批量", description = "计算最优的经济订货批量")
    public ApiResponse<Object> calculateEconomicOrderQuantity(
        @Parameter(description = "产品SKU", required = true)
        @PathVariable String sku,
        
        @Parameter(description = "年需求量", example = "10000")
        @RequestParam Double demand,
        
        @Parameter(description = "订货成本", example = "500")
        @RequestParam Double orderingCost,
        
        @Parameter(description = "单位持有成本", example = "2.5")
        @RequestParam Double holdingCost) {
        
        log.info("计算经济订货批量，SKU: {}, 需求量: {}, 订货成本: {}, 持有成本: {}", 
                sku, demand, orderingCost, holdingCost);
        
        try {
            Object eoq = aiInventoryOptimizationService.calculateEconomicOrderQuantity(
                sku, demand, orderingCost, holdingCost);
            return ApiResponse.success(eoq);
        } catch (Exception e) {
            log.error("计算经济订货批量失败: {}", e.getMessage(), e);
            return ApiResponse.error("计算经济订货批量失败");
        }
    }

    /**
     * 生成库存优化报告
     */
    @GetMapping("/report/{optimizationId}")
    @Operation(summary = "生成库存优化报告", description = "生成详细的库存优化分析报告")
    public ApiResponse<Object> generateOptimizationReport(
        @Parameter(description = "优化ID", required = true)
        @PathVariable String optimizationId) {
        
        log.info("生成库存优化报告，优化ID: {}", optimizationId);
        
        try {
            Object report = aiInventoryOptimizationService.generateOptimizationReport(optimizationId);
            return ApiResponse.success(report);
        } catch (Exception e) {
            log.error("生成优化报告失败: {}", e.getMessage(), e);
            return ApiResponse.error("生成优化报告失败");
        }
    }

    /**
     * 模拟库存优化效果
     */
    @PostMapping("/simulate")
    @Operation(summary = "模拟库存优化效果", description = "模拟实施优化策略后的效果")
    public ApiResponse<Object> simulateOptimizationEffect(
        @Valid @RequestBody InventoryOptimizationRequest request,
        
        @Parameter(description = "模拟周期（天）", example = "90")
        @RequestParam(defaultValue = "90") Integer simulationPeriod) {
        
        log.info("模拟库存优化效果，SKU数量: {}, 模拟周期: {}天", 
                request.getSkus().size(), simulationPeriod);
        
        try {
            Object simulation = aiInventoryOptimizationService.simulateOptimizationEffect(
                request, simulationPeriod);
            return ApiResponse.success(simulation);
        } catch (Exception e) {
            log.error("模拟优化效果失败: {}", e.getMessage(), e);
            return ApiResponse.error("模拟优化效果失败");
        }
    }

    /**
     * 批量获取产品需求预测
     */
    @PostMapping("/batch-demand-forecast")
    @Operation(summary = "批量获取产品需求预测", description = "批量获取多个产品的需求预测")
    public ApiResponse<Object> batchDemandForecast(
        @Parameter(description = "产品SKU列表", required = true)
        @RequestBody List<String> skus,
        
        @Parameter(description = "预测天数", example = "30")
        @RequestParam(defaultValue = "30") Integer days) {
        
        log.info("批量获取产品需求预测，SKU数量: {}, 天数: {}", skus.size(), days);
        
        try {
            // 这里可以调用批量处理逻辑
            // 暂时返回单个产品的预测作为示例
            if (!skus.isEmpty()) {
                Object forecast = aiInventoryOptimizationService.getDemandForecast(skus.get(0), days);
                return ApiResponse.success(forecast);
            }
            return ApiResponse.success("无SKU数据");
        } catch (Exception e) {
            log.error("批量获取需求预测失败: {}", e.getMessage(), e);
            return ApiResponse.error("批量获取需求预测失败");
        }
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    @Operation(summary = "健康检查", description = "AI库存优化服务健康检查")
    public ApiResponse<String> healthCheck() {
        log.info("AI库存优化服务健康检查");
        return ApiResponse.success("AI库存优化服务运行正常");
    }
}