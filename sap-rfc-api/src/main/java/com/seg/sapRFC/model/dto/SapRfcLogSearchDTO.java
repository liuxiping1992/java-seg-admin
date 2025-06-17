package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * <p>
 * 操作日志SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapRfcLogSearchDTO对象", description = "RFC操作日志")
public class SapRfcLogSearchDTO implements Serializable {

    private static final long serialVersionUID = 7244961432750568637L;
    @ApiModelProperty(value = "主键ID")
    private String id;

    @ApiModelProperty(value = "keyName")
    private String keyName;

    @ApiModelProperty(value = "SAP接口名")
    private String functionName;

    @ApiModelProperty(value = "状态")
    private Integer status;

    @ApiModelProperty(value = "SAP参数")
    private String params;

    @ApiModelProperty(value = "SAP结果")
    private String result;

    @ApiModelProperty(value = "错误信息")
    private String exString;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}