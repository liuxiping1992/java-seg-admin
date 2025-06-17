package com.seg.sapRFC.aspect;

import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.seg.sapRFC.entity.OperationLogDO;
import com.seg.model.response.Result;
import com.seg.sapRFC.service.OperationLogService;
import com.seg.sapRFC.util.TokenUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;
import java.util.List;


/**
 * @ClassName OperationLogAspect
 * @Author Administrator
 * @Describe  定义切入面类
 * @Date 2018/12/17 0017 14:49
 */
@Aspect
@Component
public class OperationLogAspect {


    @Resource
    private OperationLogService operationLogService;

    @Resource
    private TokenUtils tokenUtils;

    /**
     * 注解Pointcut切入点
     * 定义出一个或一组方法，当执行这些方法时可产生通知
     * 指向你的切面类方法
     * 由于这里使用了自定义注解所以指向你的自定义注解
     */
    @Pointcut("@annotation(com.seg.sapRFC.aspect.OperationCrmlog)")
    public void crmAspect() {
    }


    /**
     *抛出异常后通知（@AfterThrowing）：方法抛出异常退出时执行的通知
     * 注意在这里不能使用ProceedingJoinPoint
     * 不然会报错ProceedingJoinPoint is only supported for around advice
     * throwing注解为错误信息
     * @param joinPoint
     * @param ex
     */
    @AfterThrowing(value="crmAspect()", throwing="ex")
    public void afterThrowingMethod(JoinPoint joinPoint, Exception ex) throws Exception {
        HttpServletRequest httpServletRequest = getHttpServletRequest();
        JSONObject lgUser = tokenUtils.getLoginUser();
        String userFullName = lgUser != null ? lgUser.getByPath("systemUser.userFullName", String.class) : null;
        OperationLogDO operationLogDO=new OperationLogDO();
        operationLogDO.setIp(httpServletRequest.getRemoteAddr());           //ip地址
        operationLogDO.setRequestUrl(httpServletRequest.getRequestURI());   //请求地址
        operationLogDO.setMethod(httpServletRequest.getMethod());           //执行的方法
        operationLogDO.setParameter(getServiceMthodParams(joinPoint));      //请求参数
        operationLogDO.setContent(getServiceMthodDescription(joinPoint));   //日志描述
        operationLogDO.setNotes(getServiceMthodNotes(joinPoint));           //备注
        operationLogDO.setUserName(userFullName);                               //操作者
        operationLogDO.setResult("执行失败");                                   //执行结果
        operationLogDO.setExString(ex.getMessage());                        //错误信息
        operationLogDO.setCreateTime(new Date());                           //创建时间
        //将数据保存到数据库
        operationLogService.save(operationLogDO);

    }


    /**
     * 返回后通知（@AfterReturning）：在某连接点（joinpoint）
     * 正常完成后执行的通知：例如，一个方法没有抛出任何异常，正常返回
     * 方法执行完毕之后
     * 注意在这里不能使用ProceedingJoinPoint
     * 不然会报错ProceedingJoinPoint is only supported for around advice
     * crmAspect()指向需要控制的方法
     *  returning  注解返回值
     * @param joinPoint
     * @param returnValue  返回值
     * @throws Exception
     */
    @AfterReturning(value = "crmAspect()",returning = "returnValue")
    public  void doCrmLog(JoinPoint joinPoint,Object returnValue) throws Exception {
        HttpServletRequest httpServletRequest = getHttpServletRequest();
        JSONObject lgUser = tokenUtils.getLoginUser();
        String userFullName = lgUser != null ? lgUser.getByPath("systemUser.userFullName", String.class) : null;
        OperationLogDO operationLogDO =new OperationLogDO();
        operationLogDO.setIp(httpServletRequest.getRemoteAddr());           //ip地址
        operationLogDO.setRequestUrl(httpServletRequest.getRequestURI());   //请求地址
        operationLogDO.setMethod(httpServletRequest.getMethod());           //执行的方法
        operationLogDO.setParameter(getServiceMthodParams(joinPoint));      //请求参数
        operationLogDO.setContent(getServiceMthodDescription(joinPoint));   //日志描述
        operationLogDO.setNotes(getServiceMthodNotes(joinPoint));           //备注
        operationLogDO.setUserName(userFullName);                               //操作者
        if(returnValue!=null){
            /*返回值*/
            try {
                if( getServiceMthodSaveResultValue(joinPoint) ){
                    operationLogDO.setResultValue(JSONUtil.toJsonStr(returnValue));
                }
            }catch (Exception e ){
                operationLogDO.setResultValue("保存结果数据执行失败");
            }
            /*执行结果*/
            if(returnValue instanceof List){
                operationLogDO.setResult("执行成功");
            }else if(returnValue instanceof Boolean){
                Boolean flag = (Boolean) returnValue;
                if(flag){
                    operationLogDO.setResult("执行成功");
                }else{
                    operationLogDO.setResult("执行失败");
                }
            }else if(returnValue instanceof Integer){
                Integer i= (Integer) returnValue;
                if(i>0){
                    operationLogDO.setResult("执行成功");
                }else{
                    operationLogDO.setResult("执行失败");
                }
            }else if(returnValue instanceof Result){
                Result<?> result = (Result<?>) returnValue;
                String code_200 = "200";
                if( code_200.equals(result.getCode()) ){
                    operationLogDO.setResult("执行成功");
                }else{
                    operationLogDO.setResult("执行失败");
                }
            }else{
                operationLogDO.setResult("执行成功");
            }
        }
        operationLogDO.setCreateTime(new Date());                           //创建时间
        //将数据保存到数据库
        operationLogService.save(operationLogDO);
    }


    /**
     * 获取自定义注解里的日志描述
     * @param joinPoint
     * @return 返回注解里面的日志描述
     * @throws Exception
     */
    private String getServiceMthodDescription(JoinPoint joinPoint) throws Exception {
        String targetName = joinPoint.getTarget().getClass().getName(); //类名
        String methodName = joinPoint.getSignature().getName();         //方法名
        Object[] arguments = joinPoint.getArgs();                       //参数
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
                    description = method.getAnnotation(OperationCrmlog.class).description();
                    break;
                }
            }
        }
        return description;
    }

    /**
     *  获取自定义注解里的备注
     * @param joinPoint
     * @return 返回注解里的备注
     * @throws Exception
     */
    private String getServiceMthodNotes(JoinPoint joinPoint) throws Exception {
        String targetName = joinPoint.getTarget().getClass().getName(); //类名
        String methodName = joinPoint.getSignature().getName();         //方法名
        Object[] arguments = joinPoint.getArgs();                       //参数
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
                    notes = method.getAnnotation(OperationCrmlog.class).notes();
                    break;
                }
            }
        }
        return notes;
    }

    /**
     *  获取自定义注解里的保存结果数据
     * @param joinPoint
     * @return 返回注解里的保存结果数据
     * @throws Exception
     */
    private boolean getServiceMthodSaveResultValue(JoinPoint joinPoint) throws Exception {
        String targetName = joinPoint.getTarget().getClass().getName(); //类名
        String methodName = joinPoint.getSignature().getName();         //方法名
        Object[] arguments = joinPoint.getArgs();                       //参数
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
                    saveResultValue = method.getAnnotation(OperationCrmlog.class).saveResultValue();
                    break;
                }
            }
        }
        return saveResultValue;
    }

    /**
     * 获取json格式的参数用于存储到数据库中
     * @param joinPoint
     * @return
     * @throws Exception
     */
    private String getServiceMthodParams(JoinPoint joinPoint) throws Exception {
        Object[] arguments = joinPoint.getArgs();
        ObjectMapper om=new ObjectMapper();
        String parameter = "";
        try {
            parameter = om.writeValueAsString(arguments);
        }catch (Exception e){
            parameter = "无法解析的入参";
        }
        return parameter;
    }

    /**
     * 获取当前的request
     * 这里如果报空指针异常是因为单独使用spring获取request
     * 需要在配置文件里添加监听
     * <listener>
     * <listener-class>
     * org.springframework.web.context.request.RequestContextListener
     * </listener-class>
     * </listener>
     * @return
     */
    public HttpServletRequest getHttpServletRequest(){
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        ServletRequestAttributes sra = (ServletRequestAttributes)ra;
        HttpServletRequest request = sra.getRequest();
        return request;
    }



}