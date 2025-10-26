package com.demo.interview.common;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * @Description: 类描述
 * @date: 2025/10/23 16:23
 * @author: Rocky Qian
 * @since JDK 1.8
 **/

@Getter
@Setter
@EqualsAndHashCode
public class ResponseEntity<T> {

    /**
     * status：返回状态
     * message：返回状态信息
     * data：返回值
     */
    private Integer status;
    private String message;
    private T data;


    /***
     *
     * @Description 无返回值构造方法
     * @Author Rocky Qian
     * @Date 16:25 2025/10/23
     * @Param [status, message, data]
     * @return
     **/
    public ResponseEntity(Integer status, String message) {
        this.status = status;
        this.message = message;
    }

    /***
     *
     * @Description 成功构造函数
     * @Author Rocky Qian
     * @Date 16:25 2025/10/23
     * @Param [status, message, data]
     * @return
     **/
    public ResponseEntity(Integer status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }
}
