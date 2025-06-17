package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ProductionMaterialNeedSearchDTO对象", description = "产品总成需求表")
public class ProductionMaterialNeedSearchDTO implements Serializable {

    private static final long serialVersionUID = 1461738350333329715L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "产线")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty("有效物料看板信息缓存表ID")
    private String dataJsonID;

    @ApiModelProperty(value = "类型 1.程序 2.补偿")
    private Integer type;

    @ApiModelProperty(value = "状态 1.未读 2.已读")
    private Integer state;

    @ApiModelProperty(value = "成品产量")
    private Double quantity;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}