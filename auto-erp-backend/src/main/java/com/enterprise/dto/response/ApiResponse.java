package com.enterprise.dto.response;

import com.enterprise.erp.exception.BusinessException;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * 统一API响应格式
 * 
 * @author Auto ERP Team
 */
@Data
@Accessors(chain = true)
public class ApiResponse<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    /**
     * 响应码
     */
    private Integer code;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 响应数据
     */
    private T data;
    
    /**
     * 时间戳
     */
    private Long timestamp;
    
    public ApiResponse() {
        this.timestamp = System.currentTimeMillis();
    }
    
    public static <T> ApiResponse<T> success() {
        return success(null);
    }
    
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<T>()
                .setCode(200)
                .setMessage("操作成功")
                .setData(data);
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return error(500, message);
    }
    
    public static <T> ApiResponse<T> error(Integer code, String message) {
        return new ApiResponse<T>()
                .setCode(code)
                .setMessage(message);
    }
    
    public static <T> ApiResponse<T> error(BusinessException e) {
        return new ApiResponse<T>()
                .setCode(e.getCode())
                .setMessage(e.getMessage());
    }
}