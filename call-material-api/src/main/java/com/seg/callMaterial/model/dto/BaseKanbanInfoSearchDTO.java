package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 看板基础信息SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BaseKanbanInfoSearchDTO对象", description = "看板基础信息")
public class BaseKanbanInfoSearchDTO implements Serializable {

    private static final long serialVersionUID = 4515943447442825269L;

    @ApiModelProperty(value = "Kanban号")
    private String kanbanCode;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "数量")
    private Double quantity;

    @ApiModelProperty(value = "单位")
    private String units;

}