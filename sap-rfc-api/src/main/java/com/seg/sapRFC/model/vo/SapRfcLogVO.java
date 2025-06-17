package com.seg.sapRFC.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 操作日志VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "SapRfcLogVO对象", description = "RFC操作日志")
public class SapRfcLogVO implements Serializable {

    private static final long serialVersionUID = 1404120627223207977L;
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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

}