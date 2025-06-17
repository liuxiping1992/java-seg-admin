package com.seg.sapRFC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;


@EnableEurekaClient //表明这是一个eureka客户端
@SpringBootApplication
public class StartServer {

    public static void main(String[] args) {
        SpringApplication.run(StartServer.class, args);
    }
}
