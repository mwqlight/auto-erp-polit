package com.enterprise.exception;

import lombok.Getter;

/**
 * 业务异常类
 * 
 * @author Auto ERP Team
 */
@Getter
public class BusinessException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 错误码
     */
    private final Integer code;
    
    /**
     * 错误消息
     */
    private final String message;
    
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }
    
    public BusinessException(String message) {
        this(500, message);
    }
    
    public BusinessException(ErrorCode errorCode) {
        this(errorCode.getCode(), errorCode.getMessage());
    }
    
    public BusinessException(ErrorCode errorCode, String detail) {
        this(errorCode.getCode(), errorCode.getMessage() + ": " + detail);
    }
}