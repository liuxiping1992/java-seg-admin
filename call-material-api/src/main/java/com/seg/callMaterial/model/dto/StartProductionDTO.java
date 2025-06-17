package com.seg.callMaterial.model.dto;

import com.seg.callMaterial.model.vo.AvailabilityStaticMaterial;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "StartProductionDTO对象", description = "开始生产DTO")
public class StartProductionDTO implements Serializable {


    private static final long serialVersionUID = -2728518105893909496L;
    @ApiModelProperty(value = "产线	产线")    // FAG4
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码") // 0126.312.086
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存")
    List<AvailabilityStaticMaterial> componentList;
}
