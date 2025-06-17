package com.seg.sapRFC.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-09
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapFuncSearchVO对象", description = "")
public class SapFuncSearchVO implements Serializable {

    private static final long serialVersionUID = -9077169033773325436L;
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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}