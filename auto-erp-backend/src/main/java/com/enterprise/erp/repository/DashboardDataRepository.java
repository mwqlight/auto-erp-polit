package com.enterprise.erp.repository;

import com.enterprise.erp.entity.DashboardData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 仪表盘数据仓库接口
 */
@Repository
public interface DashboardDataRepository extends JpaRepository<DashboardData, Long> {
    
    /**
     * 根据数据类型和周期查询数据
     */
    List<DashboardData> findByDataTypeAndPeriodTypeAndPeriodValue(
            String dataType, String periodType, String periodValue);
    
    /**
     * 根据数据类型和周期范围查询数据
     */
    @Query("SELECT d FROM DashboardData d WHERE d.dataType = :dataType AND d.periodType = :periodType " +
           "AND d.periodValue BETWEEN :startPeriod AND :endPeriod ORDER BY d.periodValue")
    List<DashboardData> findByDataTypeAndPeriodTypeAndPeriodValueBetween(
            @Param("dataType") String dataType,
            @Param("periodType") String periodType,
            @Param("startPeriod") String startPeriod,
            @Param("endPeriod") String endPeriod);
    
    /**
     * 根据数据类型、周期类型和指标名称查询数据
     */
    List<DashboardData> findByDataTypeAndPeriodTypeAndMetricName(
            String dataType, String periodType, String metricName);
    
    /**
     * 查询最新的数据记录
     */
    @Query("SELECT d FROM DashboardData d WHERE d.dataType = :dataType AND d.periodType = :periodType " +
           "ORDER BY d.createTime DESC LIMIT 1")
    DashboardData findLatestByDataTypeAndPeriodType(
            @Param("dataType") String dataType,
            @Param("periodType") String periodType);
    
    /**
     * 根据创建时间范围查询数据
     */
    List<DashboardData> findByCreateTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
    
    /**
     * 检查指定类型的数据是否存在
     */
    boolean existsByDataTypeAndPeriodTypeAndPeriodValueAndMetricName(
            String dataType, String periodType, String periodValue, String metricName);
}