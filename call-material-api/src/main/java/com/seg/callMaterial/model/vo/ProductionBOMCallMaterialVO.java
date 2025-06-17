package com.seg.callMaterial.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ProductionBOMCallMaterialVO对象", description = "生产BOM叫料")
public class ProductionBOMCallMaterialVO implements Serializable {

    private static final long serialVersionUID = 3285922106688126688L;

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
}