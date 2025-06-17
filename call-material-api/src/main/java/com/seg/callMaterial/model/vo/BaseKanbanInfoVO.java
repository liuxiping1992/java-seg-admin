package com.seg.callMaterial.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 看板基础信息VO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BaseKanbanInfoVO对象", description = "看板基础信息")
public class BaseKanbanInfoVO implements Serializable {

    private static final long serialVersionUID = 1894818739611458928L;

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