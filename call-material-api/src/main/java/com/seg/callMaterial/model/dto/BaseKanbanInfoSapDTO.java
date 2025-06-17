package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BaseKanbanInfoSapDTO对象", description = "SAP看板基础信息")
public class BaseKanbanInfoSapDTO implements Serializable {

    private static final long serialVersionUID = 6426769358534140722L;

    @ApiModelProperty(value = "Kanban号")
    private String PKKEY;

    @ApiModelProperty(value = "零件号码")
    private String MATNR;

    @ApiModelProperty(value = "工厂代码")
    private String WERKS;

    @ApiModelProperty(value = "库位代码")
    private String PRVBE;

    @ApiModelProperty(value = "PVB代码")
    private String LGPLA;

    @ApiModelProperty(value = "数量")
    private Double BEHMG;

    @ApiModelProperty(value = "单位")
    private String MEINS;
}
