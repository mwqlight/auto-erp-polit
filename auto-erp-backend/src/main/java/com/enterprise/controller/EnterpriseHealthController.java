package com.enterprise.controller;

import com.enterprise.dto.response.ApiResponse;
import com.enterprise.dto.response.EnterpriseHealthResponse;
import com.enterprise.service.EnterpriseHealthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 企业健康度控制器
 * 
 * @author Auto ERP Team
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/enterprise-health")
@RequiredArgsConstructor
@Tag(name = "企业健康度管理", description = "企业健康度监控和预警接口")
public class EnterpriseHealthController {

    private final EnterpriseHealthService enterpriseHealthService;

    /**
     * 获取企业整体健康度
     */
    @GetMapping("/overall")
    @Operation(summary = "获取企业整体健康度", description = "获取企业整体健康度评分和状态")
    public ApiResponse<EnterpriseHealthResponse> getOverallHealth(
        @Parameter(description = "包含的业务域，多个用逗号分隔，如：finance,operations,sales,hr")
        @RequestParam(required = false) String include) {
        
        log.info("获取企业整体健康度，包含业务域: {}", include);
        
        try {
            EnterpriseHealthResponse healthData = enterpriseHealthService.getEnterpriseHealth(include);
            return ApiResponse.success(healthData);
        } catch (Exception e) {
            log.error("获取企业健康度失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取企业健康度失败");
        }
    }

    /**
     * 获取财务健康度
     */
    @GetMapping("/finance")
    @Operation(summary = "获取财务健康度", description = "获取财务业务域的健康度数据")
    public ApiResponse<EnterpriseHealthResponse.DomainHealth> getFinanceHealth() {
        log.info("获取财务健康度数据");
        
        try {
            EnterpriseHealthResponse.DomainHealth financeHealth = 
                enterpriseHealthService.getFinanceHealth();
            return ApiResponse.success(financeHealth);
        } catch (Exception e) {
            log.error("获取财务健康度失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取财务健康度失败");
        }
    }

    /**
     * 获取运营健康度
     */
    @GetMapping("/operations")
    @Operation(summary = "获取运营健康度", description = "获取运营业务域的健康度数据")
    public ApiResponse<EnterpriseHealthResponse.DomainHealth> getOperationsHealth() {
        log.info("获取运营健康度数据");
        
        try {
            EnterpriseHealthResponse.DomainHealth operationsHealth = 
                enterpriseHealthService.getOperationsHealth();
            return ApiResponse.success(operationsHealth);
        } catch (Exception e) {
            log.error("获取运营健康度失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取运营健康度失败");
        }
    }

    /**
     * 获取销售健康度
     */
    @GetMapping("/sales")
    @Operation(summary = "获取销售健康度", description = "获取销售业务域的健康度数据")
    public ApiResponse<EnterpriseHealthResponse.DomainHealth> getSalesHealth() {
        log.info("获取销售健康度数据");
        
        try {
            EnterpriseHealthResponse.DomainHealth salesHealth = 
                enterpriseHealthService.getSalesHealth();
            return ApiResponse.success(salesHealth);
        } catch (Exception e) {
            log.error("获取销售健康度失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取销售健康度失败");
        }
    }

    /**
     * 获取人力资源健康度
     */
    @GetMapping("/hr")
    @Operation(summary = "获取人力资源健康度", description = "获取人力资源业务域的健康度数据")
    public ApiResponse<EnterpriseHealthResponse.DomainHealth> getHrHealth() {
        log.info("获取人力资源健康度数据");
        
        try {
            EnterpriseHealthResponse.DomainHealth hrHealth = 
                enterpriseHealthService.getHrHealth();
            return ApiResponse.success(hrHealth);
        } catch (Exception e) {
            log.error("获取人力资源健康度失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取人力资源健康度失败");
        }
    }

    /**
     * 获取预警信息
     */
    @GetMapping("/alerts")
    @Operation(summary = "获取预警信息", description = "获取企业健康度相关的预警信息")
    public ApiResponse<Object> getAlerts() {
        log.info("获取企业健康度预警信息");
        
        try {
            var alerts = enterpriseHealthService.generateAlerts();
            return ApiResponse.success(alerts);
        } catch (Exception e) {
            log.error("获取预警信息失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取预警信息失败");
        }
    }

    /**
     * 获取AI洞察
     */
    @GetMapping("/ai-insights")
    @Operation(summary = "获取AI洞察", description = "获取基于AI分析的企业优化洞察")
    public ApiResponse<Object> getAiInsights() {
        log.info("获取AI洞察信息");
        
        try {
            var insights = enterpriseHealthService.generateAiInsights();
            return ApiResponse.success(insights);
        } catch (Exception e) {
            log.error("获取AI洞察失败: {}", e.getMessage(), e);
            return ApiResponse.error("获取AI洞察失败");
        }
    }

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    @Operation(summary = "健康检查", description = "企业健康度服务健康检查")
    public ApiResponse<String> healthCheck() {
        log.info("企业健康度服务健康检查");
        return ApiResponse.success("企业健康度服务运行正常");
    }
}