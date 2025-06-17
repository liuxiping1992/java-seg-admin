package com.seg.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 7091150108200047534L;

    private String code;
    private String msg;
    private T data;

    public static <T> Result<T> buildResult(Status status, T data, String msg) {
        return new Result<T>(status.getCode(), msg, data);
    }
    public static <T> Result<T> buildResult(Status status, T data) {
        return new Result<T>(status.getCode(), status.getReason(), data);
    }
    public static <T> Result<T> buildResult(Status status) {
        return new Result<T>(status.getCode(), status.getReason(), null);
    }
    public static <T> Result<T> buildResult(String cod, String msg) {
        return new Result<T>(cod, msg, null);
    }



    public static <T> Result<T> success() {
        return new Result<T>(Status.OK.getCode(), Status.OK.getReason(), null);
    }
    public static <T> Result<T> success(T data) {
        return new Result<T>(Status.OK.getCode(), Status.OK.getReason(), data);
    }
    public static <T> Result<T> success(T data, String msg) {
        return new Result<T>(Status.OK.getCode(), msg, data);
    }


    public static <T> Result<T> error() {
        return new Result<T>(Status.ERROR.getCode(), Status.ERROR.getReason(), null);
    }
    public static <T> Result<T> error(Status status ) {
        return new Result<T>(status.getCode(), status.getReason(), null);
    }
    public static <T> Result<T> error(Status status, String msg ) {
        return new Result<T>(status.getCode(), msg, null);
    }






    /** 下面状态为HTTP状态是200后 response中的状态码
     200	成功
     9998   在代码中任意写入reason使用
     9999   请求出错
     */

    public enum Status {
        OK("200", "成功"),
        ERROR_CUSTOM("9998", "自定义错误"),
        ERROR("9999", "请求出错");
        private String code;
        private String reason;

        Status(String code, String reason) {
            this.code = code;
            this.reason = reason;
        }
        public String getCode() {
            return code;
        }
        public String getReason() {
            return reason;
        }
        @Override
        public String toString() {
            return code + ": " + reason;
        }
    }
}