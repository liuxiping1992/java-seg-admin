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
@ApiModel(value = "SapFuncSearchSearchDTO对象", description = "")
public class SapFuncSearchSearchDTO implements Serializable {

    private static final long serialVersionUID = -1942306965043567260L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "HOST")
    private String host;

    @ApiModelProperty(value = "APPL")
    private String appl;

    @ApiModelProperty(value = "STEXT")
    private String stext;

    @ApiModelProperty(value = "GROUPNAME")
    private String groupName;

    @ApiModelProperty(value = "FUNCNAME")
    private String funcname;

    @ApiModelProperty(value = "探测出来的接口参数")
    private String params;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}