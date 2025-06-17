package com.seg.sapRFC.aspect;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.seg.sapRFC.constant.SysConstant;
import com.seg.exception.ServiceException;
import com.seg.sapRFC.model.dto.SapRfcLogDTO;
import com.seg.model.response.Result;
import com.seg.sapRFC.serviceDebug.ApikeyDebugService;
import com.seg.sapRFC.serviceDebug.SapDebugRfcLogService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;


@Aspect
@Component
public class SAPDebugRFCLogAspect {

    @Resource
    private ApikeyDebugService apikeyDebugService;
    @Resource
    private SapDebugRfcLogService sapDebugRfcLogService;

    @Pointcut("@annotation(com.seg.sapRFC.aspect.SAPDebugRFCCrmlog)")
    public void sapRfcAspect() {
    }


    @Around(value="sapRfcAspect()")
    public Object aroundMethod(ProceedingJoinPoint proceedingJoinPoint) throws Exception {
        Object result = new Object();

        String keyName = this.getHttpServletRequestKeyName();                   //ApiKey的Name
        //String description = getServiceMthodDescription(proceedingJoinPoint);   //日志描述
        //String notes = getServiceMthodNotes(proceedingJoinPoint);               //备注
        String params = getServiceMthodParams(proceedingJoinPoint);             //参数
        String functionName = getFunctionName(params);                          //SAP方法名

        SapRfcLogDTO sapRfcLogDTO = SapRfcLogDTO.builder()
                .keyName(keyName)
                .functionName(functionName)
                .status(0)
                .params(params)
                .build();
        try {
            result = proceedingJoinPoint.proceed();
            sapRfcLogDTO.setStatus(1);
            if( getServiceMthodSaveResultValue(proceedingJoinPoint) ){
                sapRfcLogDTO.setResult(JSONUtil.toJsonStr(result));
            }
        } catch (Throwable e) {
            sapRfcLogDTO.setStatus(2);
            sapRfcLogDTO.setExString(e.getMessage());
        }
        List<SapRfcLogDTO> sapRfcLogDTOList = new ArrayList<>();
        sapRfcLogDTOList.add(sapRfcLogDTO);
        sapDebugRfcLogService.saveOrUpdateList(sapRfcLogDTOList);
        System.out.println("返回后通知：执行方法结束前执行");
        return result;
    }


    /**
     * 获取自定义注解里的日志描述
     
    private String getServiceMthodDescription(JoinPoint proceedingJoinPoint) throws Exception {
        String targetName = proceedingJoinPoint.getTarget().getClass().getName(); //类名
        String methodName = proceedingJoinPoint.getSignature().getName();         //方法名
        Object[] arguments = proceedingJoinPoint.getArgs();                       //参数
        Class<?> targetClass = Class.forName(targetName);                  //通过反射获取示例对象
        Method[] methods = targetClass.getMethods();                    //通过实例对象方法数组
        String description = "";
        for(Method method : methods) {
            //判断方法名是不是一样
            if(method.getName().equals(methodName)) {
                //对比参数数组的长度
                Class<?>[] clazzs = method.getParameterTypes();
                if(clazzs.length == arguments.length) {
                    //获取注解里的日志信息
                    description = method.getAnnotation(SAPDebugRFCCrmlog.class).description();
                    break;
                }
            }
        }
        return description;
    }
    */

    /**
     *  获取自定义注解里的备注
    private String getServiceMthodNotes(ProceedingJoinPoint proceedingJoinPoint) throws Exception {
        String targetName = proceedingJoinPoint.getTarget().getClass().getName(); //类名
        String methodName = proceedingJoinPoint.getSignature().getName();         //方法名
        Object[] arguments = proceedingJoinPoint.getArgs();                       //参数
        Class<?> targetClass = Class.forName(targetName);                  //通过反射获取示例对象
        Method[] methods = targetClass.getMethods();                    //通过实例对象方法数组
        String notes = "";
        for (Method method : methods) {
            //判断方法名是不是一样
            if (method.getName().equals(methodName)) {
                //对比参数数组的长度
                Class<?>[] clazzs = method.getParameterTypes();
                if (clazzs.length == arguments.length) {
                    //获取注解里的备注
                    notes = method.getAnnotation(SAPDebugRFCCrmlog.class).notes();
                    break;
                }
            }
        }
        return notes;
    }
    */

    /**
     *  获取自定义注解里的保存结果数据
     */
    private boolean getServiceMthodSaveResultValue(ProceedingJoinPoint proceedingJoinPoint) throws Exception {
        String targetName = proceedingJoinPoint.getTarget().getClass().getName(); //类名
        String methodName = proceedingJoinPoint.getSignature().getName();         //方法名
        Object[] arguments = proceedingJoinPoint.getArgs();                       //参数
        Class<?> targetClass = Class.forName(targetName);                  //通过反射获取示例对象
        Method[] methods = targetClass.getMethods();                    //通过实例对象方法数组
        boolean saveResultValue = false;
        for (Method method : methods) {
            //判断方法名是不是一样
            if (method.getName().equals(methodName)) {
                //对比参数数组的长度
                Class<?>[] clazzs = method.getParameterTypes();
                if (clazzs.length == arguments.length) {
                    //获取注解里的备注
                    saveResultValue = method.getAnnotation(SAPDebugRFCCrmlog.class).saveResultValue();
                    break;
                }
            }
        }
        return saveResultValue;
    }

    /**
     * 获取json格式的参数用于存储到数据库中
     */
    private String getServiceMthodParams(ProceedingJoinPoint proceedingJoinPoint) throws Exception {
        Object[] arguments = proceedingJoinPoint.getArgs();
        ObjectMapper om=new ObjectMapper();
        String parameter = "";
        try {
            String temp = om.writeValueAsString(arguments);
            parameter = temp.replaceAll("\\[","").replaceAll("]","");
        }catch (Exception e){
            parameter = "无法解析的入参";
        }
        return parameter;
    }

    private String getFunctionName(String jsonStr){
        JSONObject jsonObject = JSONUtil.parseObj(jsonStr);
        return jsonObject.getByPath("functionName",String.class);
    }


    public String getHttpServletRequestKeyName(){
        String apiKey = null;
        try {
            RequestAttributes ra = RequestContextHolder.getRequestAttributes();
            ServletRequestAttributes sra = (ServletRequestAttributes)ra;
            assert sra != null;
            HttpServletRequest request = sra.getRequest();
            apiKey = request.getHeader(SysConstant.API_KEY);
        }catch (NullPointerException ex){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "HTTP请求中缺少API密钥");
        }
        if(StrUtil.isBlank(apiKey)){
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥不能为空");
        }
        String keyName = apikeyDebugService.findKeyNameByApiKey(apiKey);
        if (StrUtil.isBlank(keyName)) {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "API密钥无效");
        }
        return keyName;
    }



}