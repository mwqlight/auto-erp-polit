import request from '@/utils/request'

/**
 * 仪表盘数据接口
 */
export const dashboardApi = {
  /**
   * 获取销售数据统计
   */
  getSalesStatistics: (params?: { periodType?: string; periodValue?: string }) =>
    request.get('/api/v1/dashboard/sales-statistics', { params }),

  /**
   * 获取库存数据统计
   */
  getInventoryStatistics: () =>
    request.get('/api/v1/dashboard/inventory-statistics'),

  /**
   * 获取财务数据统计
   */
  getFinancialStatistics: (params?: { periodType?: string; periodValue?: string }) =>
    request.get('/api/v1/dashboard/financial-statistics', { params }),

  /**
   * 获取员工数据统计
   */
  getEmployeeStatistics: () =>
    request.get('/api/v1/dashboard/employee-statistics'),

  /**
   * 获取销售趋势数据
   */
  getSalesTrend: (params?: { periodType?: string; dataPoints?: number }) =>
    request.get('/api/v1/dashboard/sales-trend', { params }),

  /**
   * 获取库存预警数据
   */
  getInventoryAlerts: () =>
    request.get('/api/v1/dashboard/inventory-alerts'),

  /**
   * 获取KPI指标数据
   */
  getKPIMetrics: () =>
    request.get('/api/v1/dashboard/kpi-metrics'),

  /**
   * 获取综合仪表盘数据
   */
  getDashboardOverview: () =>
    request.get('/api/v1/dashboard/overview')
}