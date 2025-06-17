package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * <p>
 * SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapFuncCollectSearchDTO对象", description = "")
public class SapFuncCollectSearchDTO implements Serializable {

    private static final long serialVersionUID = -1873036351032116566L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "HOST")
    private String keyName;

    @ApiModelProperty(value = "描述")
    private String description;

    @ApiModelProperty(value = "备注")
    private String notes;

    @ApiModelProperty(value = "GROUPNAME")
    private String groupName;

    @ApiModelProperty(value = "FUNCNAME")
    private String funcname;

    @ApiModelProperty(value = "运行参数")
    private String params;

    @ApiModelProperty(value = "运行结果")
    private String resultStr;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}