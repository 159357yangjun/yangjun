package com.example.demo.common;
//统一返回格式
public class Result<T> {
    private int code;
    private String message;
    private T data;

    //返回成功状态
    public static <T> Result<T> success(T data) {
        Result<T> r = new Result<>();
        r.setCode(200);
        r.setMessage("success");
        r.setData(data);
        return r;
    }

    //返回空
    public static <T> Result<T> success() {
        return success(null);
    }

    //返回错误
    public static <T> Result<T> error(int code, String message) {
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMessage(message);
        return r;
    }

    //检查不出，自动返回500
    public static <T> Result<T> error(String message) {
        return error(500, message);
    }

    public int getCode() { return code; }

    public void setCode(int code) { this.code = code; }

    public String getMessage() { return message; }

    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }

    public void setData(T data) { this.data = data; }
}
