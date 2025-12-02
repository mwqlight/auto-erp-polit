package com.enterprise.service;

import com.enterprise.dto.request.InventoryOptimizationRequest;
import com.enterprise.dto.response.InventoryOptimizationResponse;

/**
 * AI库存优化服务接口
 * 
 * @author Auto ERP Team
 */
public interface AiInventoryOptimizationService {

    /**
     * 执行AI驱动的库存优化分析
     * 
     * @param request 库存优化请求参数
     * @return 库存优化响应结果
     */
    InventoryOptimizationResponse optimizeInventory(InventoryOptimizationRequest request);

    /**
     * 获取产品需求预测
     * 
     * @param sku 产品SKU
     * @param days 预测天数
     * @return 需求预测结果
     */
    Object getDemandForecast(String sku, Integer days);

    /**
     * 计算安全库存水平
     * 
     * @param sku 产品SKU
     * @param serviceLevel 服务水平目标
     * @return 安全库存计算结果
     */
    Object calculateSafetyStock(String sku, Double serviceLevel);

    /**
     * 计算经济订货批量
     * 
     * @param sku 产品SKU
     * @param demand 年需求量
     * @param orderingCost 订货成本
     * @param holdingCost 持有成本
     * @return 经济订货批量计算结果
     */
    Object calculateEconomicOrderQuantity(String sku, Double demand, Double orderingCost, Double holdingCost);

    /**
     * 生成库存优化报告
     * 
     * @param optimizationId 优化ID
     * @return 优化报告
     */
    Object generateOptimizationReport(String optimizationId);

    /**
     * 模拟库存优化效果
     * 
     * @param request 库存优化请求参数
     * @param simulationPeriod 模拟周期（天）
     * @return 模拟结果
     */
    Object simulateOptimizationEffect(InventoryOptimizationRequest request, Integer simulationPeriod);
}