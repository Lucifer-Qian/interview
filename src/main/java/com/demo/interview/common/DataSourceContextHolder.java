package com.demo.interview.common;

/**
 * @Description: 类描述
 * @date: 2025/10/25 3:16
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
public class DataSourceContextHolder {

    private static final ThreadLocal<String> contextHolder = new ThreadLocal<>();

    // 设置当前数据源
    public static void setDataSource(String dataSource) {
        contextHolder.set(dataSource);
    }

    // 获取当前数据源
    public static String getDataSource() {
        return contextHolder.get();
    }

    // 清除当前数据源
    public static void clearDataSource() {
        contextHolder.remove();
    }
}
