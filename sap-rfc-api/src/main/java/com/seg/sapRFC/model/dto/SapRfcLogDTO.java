package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * <p>
 * 操作日志DTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapRfcLogDTO对象", description = "RFC操作日志")
public class SapRfcLogDTO implements Serializable {

    private static final long serialVersionUID = -502240567994605835L;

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

}