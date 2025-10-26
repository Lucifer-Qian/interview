package com.demo.interview.common;

/**
 * @Description: 类描述
 * @date: 2025/10/23 16:08
 * @author: Rocky Qian
 * @since JDK 1.8
 **/
public enum ResponseCodeEnum {

    SUCCESS(200, "ok", ""),
    PARAMS_ERROR(40000, "请求参数错误", ""),
    NULL_ERROR(40001, "请求参数为空", ""),
    NO_LOGIN(40100, "未登录", ""),
    NO_AUTH(40101, "暂无权限访问", ""),
    SYSTEM_ERROR(50000, "系统内部异常", "");
    /**
     * code:返回码
     * message:操作响应信息
     * description:响应信息的详细描述
     */
    private final Integer code;
    private final String message;
    private final String description;

    /***
     * @Description 构造函数
     * @Author Rocky Qian
     * @Date 16:18 2025/10/23
     * @Param [code:返回码, message:操作响应信息, description:响应信息的详细描述]
     * @return ErrorCode
     **/
    ResponseCodeEnum(int code, String message, String description) {
        this.code = code;
        this.message = message;
        this.description = description;
    }

    /***
     * @Description get方法
     * @Author Rocky Qian
     * @Date 16:19 2025/10/23
     * @Param []
     * @return int
     **/
    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public String getDescription() {
        return description;
    }
}
