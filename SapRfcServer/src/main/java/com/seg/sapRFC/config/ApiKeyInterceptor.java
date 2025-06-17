package com.seg.sapRFC.config;

import cn.hutool.core.util.StrUtil;
import com.seg.sapRFC.constant.SysConstant;
import com.seg.exception.ServiceException;
import com.seg.model.response.Result;
import com.seg.sapRFC.serviceFormal.ApikeyFormalService;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ApiKeyInterceptor implements HandlerInterceptor {


    @Resource
    private ApikeyFormalService apikeyFormalService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }
        String apiKey = request.getHeader(SysConstant.API_KEY);
        if(StrUtil.isBlank(apiKey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        boolean hasApiKey = apikeyFormalService.checkApiKey(apiKey);
        if (!hasApiKey) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥无效");
        }
        return true;
    }
}
