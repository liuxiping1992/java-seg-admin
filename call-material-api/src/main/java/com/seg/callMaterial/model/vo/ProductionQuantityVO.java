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
@ApiModel(value = "控制台数据对象", description = "节点产量数据")
public class ProductionQuantityVO implements Serializable {

    private static final long serialVersionUID = -6369007127498727434L;

    @ApiModelProperty(value = "节点标题")
    String title;

    @ApiModelProperty(value = "数据")
    @Builder.Default
    List<ProductionQuantityDataVO> data = new ArrayList<>();
}
