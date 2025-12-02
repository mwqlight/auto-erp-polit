package com.enterprise.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * AI库存优化请求DTO
 * 
 * @author Auto ERP Team
 */
@Data
@Schema(description = "AI库存优化请求参数")
public class InventoryOptimizationRequest {

    @Schema(description = "产品SKU列表", required = true)
    @NotEmpty(message = "产品SKU列表不能为空")
    private List<String> skus;

    @Schema(description = "预测周期（天）", example = "30")
    @Min(value = 1, message = "预测周期必须大于0")
    @Max(value = 365, message = "预测周期不能超过365天")
    private Integer forecastPeriod = 30;

    @Schema(description = "服务水平目标（百分比）", example = "95.0")
    @DecimalMin(value = "80.0", message = "服务水平目标不能低于80%")
    @DecimalMax(value = "99.9", message = "服务水平目标不能高于99.9%")
    private BigDecimal serviceLevelTarget = new BigDecimal("95.0");

    @Schema(description = "库存持有成本率（百分比）", example = "25.0")
    @DecimalMin(value = "0.0", message = "库存持有成本率不能为负数")
    private BigDecimal holdingCostRate = new BigDecimal("25.0");

    @Schema(description = "缺货成本率（百分比）", example = "50.0")
    @DecimalMin(value = "0.0", message = "缺货成本率不能为负数")
    private BigDecimal stockoutCostRate = new BigDecimal("50.0");

    @Schema(description = "是否考虑季节性因素", example = "true")
    private Boolean considerSeasonality = true;

    @Schema(description = "是否考虑促销活动", example = "true")
    private Boolean considerPromotions = true;

    @Schema(description = "是否考虑供应商交货时间", example = "true")
    private Boolean considerLeadTime = true;

    @Schema(description = "优化目标类型", example = "COST_MINIMIZATION", 
             allowableValues = {"COST_MINIMIZATION", "SERVICE_LEVEL_MAXIMIZATION", "BALANCED"})
    @Pattern(regexp = "COST_MINIMIZATION|SERVICE_LEVEL_MAXIMIZATION|BALANCED", 
             message = "优化目标类型必须是COST_MINIMIZATION、SERVICE_LEVEL_MAXIMIZATION或BALANCED")
    private String optimizationGoal = "BALANCED";

    @Schema(description = "历史数据天数", example = "365")
    @Min(value = 30, message = "历史数据天数至少需要30天")
    private Integer historicalDataDays = 365;
}