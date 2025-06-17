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
@ApiModel(value = "控制台数据对象", description = "控制台数据对象")
public class ControlBoardVO implements Serializable {
    private static final long serialVersionUID = 8279869035579890277L;

    @ApiModelProperty(value = "生产状态")
    LineMaterialStatusVO lineMaterialStatus;

    @ApiModelProperty(value = "看板状态")
    KanBanStatusVO kanBanStatus;

    @ApiModelProperty(value = "节点产量数据")
    ProductionQuantityVO productionQuantity;

    @ApiModelProperty(value = "看板叫料")
    @Builder.Default
    List<CallKanbanVO> callKanBan = new ArrayList<>();

    @ApiModelProperty(value = "原材料消耗计数")
    @Builder.Default
    List<ComponentUseCountVO> componentUseCount = new ArrayList<>();

    @ApiModelProperty(value = "总成需求")
    @Builder.Default
    List<ProductionMaterialNeedVO> productionMaterialNeed = new ArrayList<>();

    @ApiModelProperty(value = "有效物料看板信息缓存")
    @Builder.Default
    List<AvailabilityStaticMaterial> productionBOM = new ArrayList<>();
}
