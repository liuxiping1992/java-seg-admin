package com.seg.callMaterial.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "AvailabilityStaticMaterial对象", description = "静态物料有效性")
public class AvailabilityStaticMaterial implements Serializable {

    private static final long serialVersionUID = 2119113937188910489L;
    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "数量")
    private Double quantity;

    @ApiModelProperty(value = "单位")
    private String units;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "过滤掉的物料的Id")
    private String filterId;

    @ApiModelProperty(value = "是否生效 0.不生效 1.生效")
    private Integer active;

    @ApiModelProperty(value = "看板数量")
    private Integer kanbanCount;

    @ApiModelProperty(value = "看板信息")
    @Builder.Default
    private List<BaseKanbanInfoVO> baseKanbanInfoVOs = new ArrayList<>();

}