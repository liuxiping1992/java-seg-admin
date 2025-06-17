package com.seg.callMaterial.aspect;

import java.lang.annotation.*;

/**
 * ClassName Crmlog
 * AOP日志记录 自定义注解类
 * Date 2018年12月17日  14:27
 */
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface OperationCrmlog {

    /**
     * 日志描述
     */
    String description()  default "";

    /**
     * 保存结果数据
     */
    boolean saveResultValue() default false;

    /**
     * 备注
     */
    String  notes() default "";
}
