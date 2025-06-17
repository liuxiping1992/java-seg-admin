package com.seg.sapRFC.config;


import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.seg.sapRFC.constant.SysConstant;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.ParameterBuilder;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.schema.ModelRef;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class SwaggerSAPRFCConfig {

    /**
     * 添加摘要信息
     */
    private ApiInfo apiInfo() {
        return new ApiInfoBuilder() // 用ApiInfoBuilder进行定制
                .title("sap-interface-service API")    //页面标题
                .contact(new Contact("LiuXiping", "", "Xiping.LIU@seg-automotive.com"))   //创建人
                .description("SAP Interface") //描述
                .version("1.0") //版本号
                .build();
    }


    @Bean
    public Docket createEmailControllerApi() {
        ParameterBuilder builder = new ParameterBuilder();
        builder.parameterType("header").name(SysConstant.API_KEY)
                .description("apiKey参数")
                .required(false)
                .modelRef(new ModelRef("string")); // 在swagger里显示header

        return new Docket(DocumentationType.SWAGGER_2)
                .groupName("sap-interface-service接口文档")
                // 用来创建该API的基本信息，展示在文档的页面中（自定义展示的信息）
                .apiInfo(apiInfo())
                // 添加参数
                .globalOperationParameters(Lists.newArrayList(builder.build()))
                // 设置哪些接口暴露给Swagger展示
                .select()
                //指定扫描的api包
                .apis(Predicates.or(
                        RequestHandlerSelectors.basePackage("com.seg.sapRFC.controller"),
                        RequestHandlerSelectors.basePackage("com.seg.sapRFC.codeGenerator")
                ))
                //扫描所有 							.apis(RequestHandlerSelectors.any())
                //扫描/BaseModule/开头的路径			.paths(PathSelectors.ant("/BaseModule/**"))
                //过滤扫描/open/hsc/开头的路径			.paths(PathSelectors.regex("^(?!\\/open\\/hsc\\/).*"))
                .build();
    }


}