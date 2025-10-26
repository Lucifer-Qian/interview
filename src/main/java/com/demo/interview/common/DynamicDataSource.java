package com.demo.interview.common;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

/**
 * @Description: 类描述
 * @date: 2025/10/25 3:14
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
public class DynamicDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        // 返回当前线程中存储的数据源标识
        return DataSourceContextHolder.getDataSource();
    }
}
