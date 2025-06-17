package com.seg.callMaterial.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * VO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ComponentUseCountVO对象", description = "")
public class ComponentUseCountVO implements Serializable {

    private static final long serialVersionUID = -4540239884046646600L;
    @ApiModelProperty(value = "产线")
    private String lineCode;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "PVB代码/供应区域")
    private String pvbCode;

    @ApiModelProperty(value = "已消耗数量")
    private Double useCount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "")
    private String id;

    @ApiModelProperty(value = "看板剩余数量")
    private Double remainCount;

}