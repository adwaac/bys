package com.example.bys;

import lombok.Data;

/**
 * 统一返回结果
 */
@Data
public class Result<T> {
    private int code; // 状态码：200成功，401未授权，500异常
    private String msg; // 提示信息
    private T data; // 数据

    // 成功响应（带数据）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 失败响应
    public static <T> Result<T> fail(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}
