package com.seg.sapRFC.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
* <p>
* 操作日志VO
* </p>
*
* @author LIU XI PING
* @since 2024-01-23
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "OperationLogVO对象", description = "操作日志")
public class OperationLogVO implements Serializable {

    @ApiModelProperty(value = "主键ID")
    private String id;

    @ApiModelProperty(value = "ip地址")
    private String ip;

    @ApiModelProperty(value = "请求地址")
    private String requestUrl;

    @ApiModelProperty(value = "执行的方法")
    private String method;

    @ApiModelProperty(value = "操作结果")
    private String result;

    @ApiModelProperty(value = "请求参数")
    private String parameter;

    @ApiModelProperty(value = "返回值")
    private String resultValue;

    @ApiModelProperty(value = "错误信息")
    private String exString;

    @ApiModelProperty(value = "日志描述")
    private String content;

    @ApiModelProperty(value = "备注")
    private String notes;

    @ApiModelProperty(value = "操作者")
    private String userName;

    @ApiModelProperty("创建时间")
    private Date createTime;

}