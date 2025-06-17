package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ComponentUseCountDTO对象", description = "")
public class ComponentUseCountDTO implements Serializable {

    private static final long serialVersionUID = -9138295603277784093L;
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

    @ApiModelProperty(value = "看板剩余数量")
    private Double remainCount;

    @ApiModelProperty(value = "")
    private String id;

}