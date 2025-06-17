package com.seg.exception;


import com.seg.model.response.Result;

/**
 * 自定义异常
 */

public class ServiceException extends RuntimeException {

    private static final long serialVersionUID = 365588983104861394L;
    private String code;

    public String getCode() {
        return code;
    }

    public ServiceException(String code, String msg) {
        super(msg);
        this.code = code;
    }

    public ServiceException(Result.Status status) {
        super(status.getReason());
        this.code = status.getCode();
    }

    public ServiceException(Result.Status status, String msg) {
        super(msg);
        this.code = status.getCode();
    }

}
