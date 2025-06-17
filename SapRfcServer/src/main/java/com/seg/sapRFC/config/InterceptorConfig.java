package com.seg.sapRFC.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class InterceptorConfig implements WebMvcConfigurer {



    /**
     * 添加拦截器，并指定拦截路径
     *
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor( jwtInterceptor() )
                .addPathPatterns("/sapInterface/segFormal/**");
    }*/

    /**
     * jwt拦截器
     * */
    @Bean
    public ApiKeyInterceptor jwtInterceptor() {
        return new ApiKeyInterceptor();
    }


    /* Cors的跨域 */
    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry
                // 配置可以被跨域的路径
                .addMapping("/**")
                // 代表允许所有的请求域名访问我们的跨域资源
                .allowedOrigins("*")
                // 允许所有的请求header访问，可以自定义设置任意请求头信息
                .allowedMethods("POST", "GET", "PUT", "OPTIONS", "DELETE")
                // 响应头表示是否可以将请求的响应暴露给页面
                .allowCredentials(true)
                .allowedHeaders("*")
                // 配置客户端缓存预检请求的响应时间（单位为秒）
                .maxAge(3600);
    }


}
