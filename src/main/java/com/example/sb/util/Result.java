package com.example.sb.util;

public record Result<T>(int code, String message, T data) {
    public static Result<Void> ok() {
        return ok(null);
    }

    public static <T> Result<T> ok(T data) {
        return new Result<>(200, "操作成功", data);
    }

    public static Result<Void> fail(int code, String message) {
        return new Result<>(code, message, null);
    }

    public static Result<Void> fail(String message) {
        return fail(400, message);
    }
}