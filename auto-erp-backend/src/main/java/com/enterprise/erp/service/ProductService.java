package com.enterprise.erp.service;

import com.enterprise.erp.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 产品服务接口
 */
public interface ProductService {
    
    /**
     * 创建产品
     */
    Product createProduct(Product product);
    
    /**
     * 更新产品信息
     */
    Product updateProduct(Long id, Product product);
    
    /**
     * 删除产品
     */
    void deleteProduct(Long id);
    
    /**
     * 根据ID查询产品
     */
    Product getProductById(Long id);
    
    /**
     * 根据产品编码查询产品
     */
    Product getProductByProductCode(String productCode);
    
    /**
     * 分页查询产品列表
     */
    Page<Product> getProducts(Pageable pageable);
    
    /**
     * 根据分类查询产品列表
     */
    List<Product> getProductsByCategory(String category);
    
    /**
     * 根据状态查询产品列表
     */
    List<Product> getProductsByStatus(String status);
    
    /**
     * 根据名称模糊查询产品
     */
    List<Product> searchProductsByName(String name);
    
    /**
     * 检查产品编码是否存在
     */
    boolean existsByProductCode(String productCode);
    
    /**
     * 更新产品库存
     */
    Product updateStock(Long id, Integer stockQuantity);
    
    /**
     * 更新产品价格
     */
    Product updatePrice(Long id, Double purchasePrice, Double salePrice);
    
    /**
     * 获取低库存产品列表
     */
    List<Product> getLowStockProducts(Integer threshold);
}