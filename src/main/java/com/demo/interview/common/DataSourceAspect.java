package com.demo.interview.common;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


/**
 * @Description: 类描述
 * @date: 2025/10/25 3:15
 * @author: Rocky Qian
 * @since JDK 1.8
 **/

@Aspect
@Component
public class DataSourceAspect {

    @Before("@annotation(dataSource)")  // 在 @DataSource 注解的方法执行前切换数据源
    public void switchDataSource(DataSource dataSource) {
        // 获取 @DataSource 注解中配置的值
        String dataSourceKey = dataSource.value();
        // 将当前线程的数据源设置为指定的数据源
        DataSourceContextHolder.setDataSource(dataSourceKey);
    }

    @After("@annotation(dataSource)")  // 方法执行后清理数据源
    public void clearDataSource(DataSource dataSource) {
        // 清理当前线程的数据源
        DataSourceContextHolder.clearDataSource();
    }

    @AfterThrowing("@annotation(dataSource)")  // 异常时清理数据源
    public void handleException(DataSource dataSource) {
        DataSourceContextHolder.clearDataSource();
    }
}
