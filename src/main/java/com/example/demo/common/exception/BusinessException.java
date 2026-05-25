package com.example.demo.common.exception;

public class BusinessException extends RuntimeException {//继承运行时异常（Exception运行时异常）
    private final int code;//静态最终

    public BusinessException(int code, String message) {//构造函数
        super(message);//调用父类构造函数，返回错误信息
        this.code = code;
    }

    public BusinessException(String message) {
        this(500, message);
    }

    public int getCode() {
        return code;
    }
}
