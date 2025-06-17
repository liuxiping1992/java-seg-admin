package com.seg.callMaterial.config;


import com.google.common.base.Predicates;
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
public class SwaggerReadMaterialConfig {

    /**
     * 添加摘要信息
     */
    private ApiInfo apiInfo() {
        return new ApiInfoBuilder() // 用ApiInfoBuilder进行定制
                .title("read-material-service API")    //页面标题
                .contact(new Contact("LiuXiping", "", "78989658@qq.com"))   //创建人
                .description("read-material-service模块 API 接口") //描述
                .version("1.0") //版本号
                .build();
    }


    @Bean
    public Docket createEmailControllerApi() {
        ParameterBuilder builder = new ParameterBuilder();
        builder.parameterType("header").name("token")
                .description("header参数")
                .required(false)
                .modelRef(new ModelRef("string")); // 在swagger里显示header

        return new Docket(DocumentationType.SWAGGER_2)
                .groupName("read-material-service接口文档")
                // 用来创建该API的基本信息，展示在文档的页面中（自定义展示的信息）
                .apiInfo(apiInfo())
                // 添加参数
                //.globalOperationParameters(Lists.newArrayList(builder.build()))
                // 设置哪些接口暴露给Swagger展示
                .select()
                //指定扫描的api包
                .apis(Predicates.or(
                        RequestHandlerSelectors.basePackage("com.seg.callMaterial.controller")
                ))
                //扫描所有
                // .apis(RequestHandlerSelectors.any())
                //扫描/BaseModule/开头的路径			.paths(PathSelectors.ant("/BaseModule/**"))
                //过滤扫描/open/hsc/开头的路径			.paths(PathSelectors.regex("^(?!\\/open\\/hsc\\/).*"))
                .build();
    }


}