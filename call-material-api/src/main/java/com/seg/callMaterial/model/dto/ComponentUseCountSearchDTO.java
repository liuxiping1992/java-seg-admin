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
@ApiModel(value = "ComponentUseCountSearchDTO对象", description = "")
public class ComponentUseCountSearchDTO implements Serializable {

    private static final long serialVersionUID = 4912204639936546768L;
    @ApiModelProperty(value = "产线")
    private String lineCode;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "PVB代码/供应区域")
    private String pvbCode;

    @ApiModelProperty(value = "已消耗数量")
    private Double useCount;

    @ApiModelProperty(value = "")
    private String id;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}