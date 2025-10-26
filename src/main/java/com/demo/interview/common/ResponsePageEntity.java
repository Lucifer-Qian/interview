package com.demo.interview.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Description: 类描述
 * @date: 2025/10/23 18:25
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
@Getter
@Setter
@EqualsAndHashCode
public class ResponsePageEntity<T> {


    /**
     * status：返回状态
     * message：返回状态信息
     * totalElements:总记录数
     * size:每页记录数
     * number:当前页码
     * content:数据列表
     */
    private Integer status;
    private String message;
    private Long total;
    private Integer page;
    private Integer pageSize;
    private List<T> content;

    /***
     *
     * @Description 构造方法
     * @Author Rocky Qian
     * @Date 18:30 2025/10/23
     * @Param [status, message, totalElements, size, number, totalPages, content]
     * @return
     **/
    public ResponsePageEntity(Integer status, String message, Long total, Integer page, Integer pageSize, List<T> content) {
        this.status = status;
        this.message = message;
        this.total = total == null ? 0 : total;
        this.page = page == null ? 0 : page;
        this.pageSize = pageSize == null ? 0 : pageSize;
        this.content = content;
    }

}
