package org.demo.base.mode;

import java.io.Serializable;

public class ResponseBean<T> implements Serializable {

    // http 状态码
    private int code;

    // 返回信息
    private String msg;

    // 返回的数据
    private T data;

    public ResponseBean() {
    }

    public ResponseBean(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }


    public static <T> ResponseBean<T> success(T data) {
        ResponseBean<T> result = new ResponseBean<>();
        result.code = 1;
        result.data = data;
        return result;
    }

    public static <T> ResponseBean<T> error(Integer code, String message) {
        ResponseBean<T> result = new ResponseBean<>();
        result.code = code;
        result.msg = message;
        return result;
    }

}
