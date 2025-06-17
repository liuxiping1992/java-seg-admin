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
@ApiModel(value = "AvailabilitySearchDTO对象", description = "静态物料有效性搜索对象")
public class AvailabilitySearchDTO implements Serializable {

    private static final long serialVersionUID = -7531671881531282924L;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

}