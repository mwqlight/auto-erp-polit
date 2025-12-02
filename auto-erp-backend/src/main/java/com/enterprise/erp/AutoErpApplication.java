package com.enterprise.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 企业智能ERP全景驾驶舱应用启动类
 * 
 * @author Auto ERP Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
public class AutoErpApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoErpApplication.class, args);
    }
}