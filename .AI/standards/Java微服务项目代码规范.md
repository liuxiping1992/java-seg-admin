# Java微服务项目代码规范

## 1. 项目结构规范

### 1.1 模块命名规范
- **API模块**: `{业务名}-api` (如: machine-api, eco-api)
- **基础模块**: `{业务名}-base` (如: machine-base)
- **服务模块**: `{业务名}Server` (如: MachineServer, EcoServer)
- **网关模块**: `GatewayServer`
- **注册中心**: `EurekaServer`

### 1.2 包结构规范
```
com.seg.{业务模块}
├── controller/     # 控制器层
├── service/        # 服务接口层
├── service.impl/   # 服务实现层
├── mapper/         # 数据访问层
├── entity/         # 实体类(DO)
├── model/
│   ├── dto/        # 数据传输对象
│   ├── vo/         # 视图对象
│   └── enums/      # 枚举类
├── config/         # 配置类
├── exception/      # 异常类
└── aspect/         # 切面类
```

## 2. 命名规范

### 2.1 类命名规范
- **Controller**: `{业务名}Controller`
- **Service接口**: `{业务名}Service` 或 `I{业务名}Service`
- **Service实现**: `{业务名}ServiceImpl`
- **Mapper**: `{业务名}Mapper`
- **实体类**: `{业务名}DO` (Data Object)
- **DTO**: `{业务名}DTO`
- **VO**: `{业务名}VO`
- **SearchDTO**: `{业务名}SearchDTO`
- **枚举**: `{业务名}Enum`
- **配置类**: `{业务名}Config`
- **异常类**: `{业务名}Exception`

### 2.2 方法命名规范
- **查询单个**: `findOne(SearchDTO searchDTO)`
- **查询列表**: `findList(SearchDTO searchDTO)`
- **分页查询**: `findPage(IPageNumDTO pageDTO, SearchDTO searchDTO)`
- **批量保存或更新**: `saveOrUpdateList(List<DTO> dtoList)`
- **根据ID删除**: `deleteByID(List<String> ids)`
- **Excel导入**: `importExcel(MultipartFile file, String mode)`
- **Excel导出**: `exportExcel(HttpServletResponse response)`

### 2.3 变量命名规范
- 使用驼峰命名法
- 布尔类型变量使用 `is`、`has`、`can` 等前缀
- 集合类型变量使用复数形式或添加 `List`、`Map` 后缀
- 常量使用全大写，单词间用下划线分隔

## 3. 注解规范

### 3.1 类级别注解
```java
@Api(tags = "【业务模块名称】")
@RestController
@RequestMapping("/模块名/业务名")
public class BusinessController {
    // 实现代码
}
```

### 3.2 方法级别注解
```java
@OperationCrmlog(description = "【业务模块】-操作描述", saveResultValue = false)
@ApiOperation(value = "操作描述")
@GetMapping("/findOne")
public Result<BusinessVO> findOne(BusinessSearchDTO searchDTO) {
    // 实现代码
}
```

### 3.3 实体类注解
```java
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BusinessDTO对象", description = "业务描述")
public class BusinessDTO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty(value = "字段描述")
    private String fieldName;
}
```

## 4. 代码结构规范

### 4.1 Controller层规范
```java
@Api(tags = "【业务模块】")
@RestController
@RequestMapping("/模块名/业务名")
public class BusinessController {

    @Resource
    private BusinessService businessService;

    @OperationCrmlog(description = "【业务模块】-查询一个", saveResultValue = false)
    @ApiOperation(value = "查询一个")
    @GetMapping("/findOne")
    public Result<BusinessVO> findOne(BusinessSearchDTO searchDTO) {
        return Result.success(businessService.findOne(searchDTO));
    }
    
    // 其他标准方法...
}
```

### 4.2 Service层规范
```java
public interface BusinessService extends IService<BusinessDO> {
    
    /**
     * 查询一个
     */
    BusinessVO findOne(BusinessSearchDTO searchDTO);
    
    /**
     * 查询清单
     */
    List<BusinessVO> findList(BusinessSearchDTO searchDTO);
    
    /**
     * 查询分页
     */
    IPage<BusinessVO> findPage(IPageNumDTO pageDTO, BusinessSearchDTO searchDTO);
    
    /**
     * 批量新增或者更新
     */
    boolean saveOrUpdateList(List<BusinessDTO> dtoList);
    
    /**
     * 根据ids删除
     */
    boolean deleteByID(List<String> ids);
}
```

### 4.3 实体类规范
```java
@Getter
@Setter
@TableName("SCHEMA.table_name")
@ApiModel(value = "BusinessDO", description = "业务表")
public class BusinessDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    @ApiModelProperty("创建时间")
    @TableField(value = "createTime", fill = FieldFill.INSERT)
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField(value = "updateTime", fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;
}
```

## 5. 异常处理规范

### 5.1 自定义异常
使用全局的com.seg.exception.ServiceException
```java
public class ServiceException extends RuntimeException {

    private static final long serialVersionUID = 365588983104861394L;
    private String code;

    public String getCode() {
        return code;
    }

    public ServiceException(String code, String msg) {
        super(msg);
        this.code = code;
    }

    public ServiceException(Result.Status status) {
        super(status.getReason());
        this.code = status.getCode();
    }

    public ServiceException(Result.Status status, String msg) {
        super(msg);
        this.code = status.getCode();
    }

}
```

### 5.2 全局异常处理
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(ServiceException.class)
    public Result<Void> handleServiceException(ServiceException e) {
        return Result.error(e.getCode(), e.getMessage());
    }
}
```

## 6. 配置规范

### 6.1 应用配置
```yaml
server:
  port: 80xx  # 端口规范: 8001-8099

spring:
  application:
    name: service-name
  profiles:
    active: [dataBase, redis]
  jackson:
    date-format: yyyy-MM-dd HH:mm:ss
    time-zone: GMT+8

eureka:
  client:
    register-with-eureka: true
    fetch-registry: true
    serviceUrl:
      defaultZone: http://true:123@readheat:7001/eureka
```

### 6.2 线程池配置
```java
@Configuration
@EnableAsync
public class AsyncConfig implements AsyncConfigurer {
    
    @Bean("asyncPoolTaskExecutor")
    public ThreadPoolTaskExecutor executor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(10);
        taskExecutor.setMaxPoolSize(100);
        taskExecutor.setQueueCapacity(50);
        taskExecutor.setKeepAliveSeconds(200);
        taskExecutor.setThreadNamePrefix("async-");
        taskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        taskExecutor.initialize();
        return taskExecutor;
    }
}
```

## 7. 日志规范

### 7.1 日志级别
- **ERROR**: 系统错误，需要立即处理
- **WARN**: 警告信息，需要关注
- **INFO**: 一般信息，业务流程关键节点
- **DEBUG**: 调试信息，开发阶段使用

### 7.2 日志格式
```java
@Slf4j
public class BusinessService {
    
    public void businessMethod(String param) {
        log.info("开始执行业务方法, 参数: {}", param);
        try {
            // 业务逻辑
            log.info("业务方法执行成功");
        } catch (Exception e) {
            log.error("业务方法执行失败, 参数: {}, 错误: {}", param, e.getMessage(), e);
            throw new ServiceException("业务执行失败");
        }
    }
}
```

## 8. 数据库规范

### 8.1 表命名规范
- 使用小写字母和下划线
- 表名前缀使用模块名: `MACHINE.basic_work_station`
- 临时表使用 `temp_` 前缀
- 备份表使用 `bak_` 前缀

### 8.2 字段命名规范
- 主键统一使用 `id`
- 创建时间: `createTime` 或 `create_time`
- 更新时间: `updateTime` 或 `update_time`
- 删除标记: `deleted` (0-未删除, 1-已删除)
- 状态字段: `status`

## 9. API设计规范

### 9.1 RESTful API规范
- **GET**: 查询操作
- **POST**: 新增、复杂查询、批量操作
- **PUT**: 更新操作
- **DELETE**: 删除操作

### 9.2 响应格式规范
使用全局的com.seg.model.response.Result
```java
public class Result<T> {
    private String code;    // 响应码
    private String message; // 响应消息
    private T data;         // 响应数据
}
```

## 10. 代码质量要求

### 10.1 代码复杂度
- 单个方法行数不超过50行
- 单个类行数不超过500行
- 圈复杂度不超过10

### 10.2 注释要求
- 所有public方法必须有JavaDoc注释
- 复杂业务逻辑必须有行内注释
- 类级别必须有说明注释

### 10.3 代码检查
- 使用SonarQube进行代码质量检查
- 代码覆盖率不低于70%
- 不允许有重复代码块

## 11. 版本管理规范

### 11.1 Git提交规范
```
feat: 新功能
fix: 修复bug
docs: 文档更新
style: 代码格式调整
refactor: 重构
test: 测试相关
chore: 构建过程或辅助工具的变动
```

### 11.2 分支管理
- **master**: 主分支，生产环境代码
- **develop**: 开发分支
- **feature/xxx**: 功能分支
- **hotfix/xxx**: 热修复分支
- **release/xxx**: 发布分支