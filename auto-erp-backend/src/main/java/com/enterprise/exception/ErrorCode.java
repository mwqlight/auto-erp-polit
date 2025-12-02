package com.enterprise.exception;

import lombok.Getter;

/**
 * 错误码枚举
 * 
 * @author Auto ERP Team
 */
@Getter
public enum ErrorCode {
    
    // 系统级错误码 (10000-19999)
    SYSTEM_ERROR(10000, "系统异常"),
    PARAM_ERROR(10001, "参数错误"),
    DATA_NOT_FOUND(10002, "数据不存在"),
    DATA_ALREADY_EXISTS(10003, "数据已存在"),
    PERMISSION_DENIED(10004, "权限不足"),
    UNAUTHORIZED(10005, "未授权访问"),
    SERVICE_UNAVAILABLE(10006, "服务不可用"),
    
    // 业务级错误码 (20000-29999)
    ENTERPRISE_HEALTH_DATA_ERROR(20001, "企业健康度数据异常"),
    INVENTORY_OPTIMIZATION_ERROR(20002, "库存优化计算异常"),
    FINANCIAL_ANALYSIS_ERROR(20003, "财务分析异常"),
    SUPPLY_CHAIN_ANALYSIS_ERROR(20004, "供应链分析异常"),
    PRODUCTION_ANALYSIS_ERROR(20005, "生产分析异常"),
    SALES_ANALYSIS_ERROR(20006, "销售分析异常"),
    HR_ANALYSIS_ERROR(20007, "人力资源分析异常"),
    PROJECT_ANALYSIS_ERROR(20008, "项目分析异常"),
    INNOVATION_ANALYSIS_ERROR(20009, "创新分析异常"),
    AI_DECISION_ERROR(20010, "AI决策异常"),
    
    // 数据访问错误码 (30000-39999)
    DATABASE_ERROR(30001, "数据库操作异常"),
    CACHE_ERROR(30002, "缓存操作异常"),
    DATA_INTEGRITY_ERROR(30003, "数据完整性异常"),
    
    // 外部服务错误码 (40000-49999)
    EXTERNAL_SERVICE_ERROR(40001, "外部服务异常"),
    API_CALL_ERROR(40002, "API调用异常"),
    THIRD_PARTY_ERROR(40003, "第三方服务异常");
    
    private final Integer code;
    private final String message;
    
    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}