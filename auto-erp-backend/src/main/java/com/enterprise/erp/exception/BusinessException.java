package com.enterprise.erp.exception;

import lombok.Getter;

/**
 * 业务异常类
 * 
 * @author Auto ERP Team
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误信息
     */
    private final String message;

    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BusinessException(String message) {
        super(message);
        this.code = 400;
        this.message = message;
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
        this.code = 400;
        this.message = message;
    }

    /**
     * 常用业务异常
     */
    public static class Common {
        public static final BusinessException USER_NOT_FOUND = new BusinessException(10001, "用户不存在");
        public static final BusinessException USER_DISABLED = new BusinessException(10002, "用户已被禁用");
        public static final BusinessException INVALID_CREDENTIALS = new BusinessException(10003, "用户名或密码错误");
        public static final BusinessException UNAUTHORIZED = new BusinessException(10004, "未授权访问");
        public static final BusinessException FORBIDDEN = new BusinessException(10005, "权限不足");
        public static final BusinessException DATA_NOT_FOUND = new BusinessException(10006, "数据不存在");
        public static final BusinessException DATA_EXISTS = new BusinessException(10007, "数据已存在");
        public static final BusinessException PARAM_ERROR = new BusinessException(10008, "参数错误");
        public static final BusinessException OPERATION_FAILED = new BusinessException(10009, "操作失败");
        public static final BusinessException SYSTEM_ERROR = new BusinessException(10010, "系统错误");
    }

    /**
     * 用户相关异常
     */
    public static class User {
        public static final BusinessException USERNAME_EXISTS = new BusinessException(11001, "用户名已存在");
        public static final BusinessException EMAIL_EXISTS = new BusinessException(11002, "邮箱已存在");
        public static final BusinessException PHONE_EXISTS = new BusinessException(11003, "手机号已存在");
        public static final BusinessException PASSWORD_ERROR = new BusinessException(11004, "密码错误");
        public static final BusinessException OLD_PASSWORD_ERROR = new BusinessException(11005, "旧密码错误");
    }

    /**
     * 文件相关异常
     */
    public static class File {
        public static final BusinessException UPLOAD_FAILED = new BusinessException(12001, "文件上传失败");
        public static final BusinessException FILE_TOO_LARGE = new BusinessException(12002, "文件大小超过限制");
        public static final BusinessException FILE_TYPE_NOT_SUPPORTED = new BusinessException(12003, "文件类型不支持");
        public static final BusinessException FILE_NOT_FOUND = new BusinessException(12004, "文件不存在");
    }

    /**
     * 业务数据异常
     */
    public static class Business {
        public static final BusinessException INVENTORY_INSUFFICIENT = new BusinessException(13001, "库存不足");
        public static final BusinessException ORDER_STATUS_ERROR = new BusinessException(13002, "订单状态错误");
        public static final BusinessException PAYMENT_FAILED = new BusinessException(13003, "支付失败");
        public static final BusinessException STOCK_WARNING = new BusinessException(13004, "库存预警");
        public static final BusinessException FINANCE_WARNING = new BusinessException(13005, "财务预警");
    }
}