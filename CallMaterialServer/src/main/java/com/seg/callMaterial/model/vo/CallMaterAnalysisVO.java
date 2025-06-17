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
@ApiModel(value = "大屏展示驾驶舱数据对象", description = "大屏展示驾驶舱数据对象")
public class CallMaterAnalysisVO implements Serializable {

    private static final long serialVersionUID = -2966026668011697379L;

    @ApiModelProperty(value = "成功率")
    List<Double> successRate;

    @ApiModelProperty(value = "物料看板类型数量")
    List<NameCountVO> kanBanTypeCount;

    @ApiModelProperty(value = "物料看板总数")
    Long kanBanTotal;
    @ApiModelProperty(value = "物料看板状态数量")
    List<NameCountVO> kanBanStatusCount;

    @ApiModelProperty(value = "当天物料看板状态数量")
    List<NameCountVO> dayKanBanStatusCount;

    @ApiModelProperty(value = "在使用的产线数")
    Long lineUse;
    @ApiModelProperty(value = "产线数")
    Long lineTotal;

    @ApiModelProperty(value = "表格数据")
    @Builder.Default
    List<List<Object>> tableList = new ArrayList<>();

}
