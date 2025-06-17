package com.seg.callMaterial.exception;

import com.seg.exception.ServiceException;
import com.seg.model.response.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @className: GlobalExceptionHandler
 * @author: LiuXiping
 * @date: 2022-12-12 09:36
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 如果抛出的的是 ServiceException 则调用该方法
     * 目的 把HTTP的状态改成成功(200) 错误的信息放到HTTP的Body中走Result类的结构
     *
     * @param se 业务异常
     * @return Result
     */
    @ExceptionHandler(ServiceException.class)
    @ResponseBody
    public Result<?> handle(ServiceException se) {
        return Result.buildResult(se.getCode(), se.getMessage());
    }

}
