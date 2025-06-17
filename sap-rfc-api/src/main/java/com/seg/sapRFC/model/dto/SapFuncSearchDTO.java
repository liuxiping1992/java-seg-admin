package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapFuncSearchDTO对象", description = "")
public class SapFuncSearchDTO implements Serializable {

    private static final long serialVersionUID = -8646851616659825516L;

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

}