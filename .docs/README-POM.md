# Eureka_Gateway 项目依赖说明文档

## 项目结构
项目采用多模块Maven结构，包含以下模块：
- `Eureka_Gateway` (1.0.0) - 父模块
- `EurekaServer` (1.1.2-SNAPSHOT) - 服务注册中心模块
- `GatewayServer` (1.1.2-SNAPSHOT) - 网关服务模块
- `result-api` (1.1.2-RELEASE) - 通用结果API模块

## 私有依赖版本
项目主要使用Spring Cloud生态组件，不依赖私有组件。

## 依赖关系图

### EurekaServer 模块主要依赖
```
EurekaServer
└── spring-cloud-starter-netflix-eureka-server
```

### GatewayServer 模块主要依赖
```
GatewayServer
├── spring-cloud-starter-gateway
├── spring-cloud-starter-netflix-eureka-client
└── result-api
```

## 依赖介绍

### Spring生态
- Spring Boot: 2.3.12.RELEASE
- Spring Cloud: Hoxton.SR12
- Spring Cloud Alibaba: 2.2.6.RELEASE

### API文档
- Springfox Swagger2: 2.8.0
- Swagger Annotations: 1.5.14
- Swagger Bootstrap UI: 1.9.2

### 工具库
- Hutool: 5.7.19
- Fastjson: 1.2.83
- Java JWT: 3.10.3
- Apache POI: 4.1.2
- Velocity: 2.3
- Forest HTTP: 1.5.14

### 微服务组件
- Spring Cloud Gateway
- Spring Cloud Netflix Eureka Server/Client
- Spring Cloud Alibaba

## 注意事项

1. 版本管理
   - 项目使用Maven属性统一管理版本号
   - 所有依赖版本都在父pom中统一定义

2. 微服务架构
   - 使用Eureka作为服务注册中心
   - 使用Spring Cloud Gateway作为API网关
   - 支持服务注册、发现和路由

3. 文档支持
   - 使用Swagger 2.8.0版本生成API文档
   - 使用Swagger Bootstrap UI提供更友好的文档界面

## 依赖冲突说明
目前项目依赖版本匹配良好，未发现明显的版本冲突。主要的依赖如Spring Boot、Spring Cloud等都保持了版本一致性。

## 环境要求
- JDK: 1.8
- Maven: 3.x
- Spring Boot: 2.3.12.RELEASE
- Spring Cloud: Hoxton.SR12
