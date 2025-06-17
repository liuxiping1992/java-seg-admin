package com.seg.callMaterial.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "控制台数据对象", description = "节点产量数据")
public class ProductionQuantityDataVO implements Serializable {

    private static final long serialVersionUID = -6369007127498727434L;

    @ApiModelProperty(value = "小时区间")
    String hourNumber;

    @ApiModelProperty(value = "产量")
    Integer quantity;

    @ApiModelProperty(value = "时间区间")
    String timeFrame;
    
}
