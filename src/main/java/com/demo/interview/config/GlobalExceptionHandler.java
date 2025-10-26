package com.demo.interview.config;

import com.demo.interview.common.ResponseCodeEnum;
import com.demo.interview.common.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


/**
 * @Description: 类描述
 * @date: 2025/10/23 16:28
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
@ControllerAdvice
public class GlobalExceptionHandler {

    /****
     * @Description 统一异常处理
     * @Author Rocky Qian
     * @Date 16:30 2025/10/23
     * @Param [ex]
     * @return com.demo.interview.common.ResponseEntity<java.lang.Object>
     **/
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGeneralException(Exception ex) {
        return new ResponseEntity<>(ResponseCodeEnum.SYSTEM_ERROR.getCode(), ex.getMessage());
    }
}
