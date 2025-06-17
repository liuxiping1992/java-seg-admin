package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "LineMaterialRecordSearchDTO对象", description = "产线总成换型记录")
public class LineMaterialRecordSearchDTO implements Serializable {

    private static final long serialVersionUID = -7285675615085858541L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存表ID")
    private String dataJsonID;
}