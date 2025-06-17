package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 产线总成生产状态DTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "LineMaterialStatusDTO对象", description = "产线总成生产状态")
public class LineMaterialStatusDTO implements Serializable {

    private static final long serialVersionUID = 3026252691059549906L;
    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "状态 1.启用生产 2 停止生产")
    private Integer status;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存表ID")
    private String dataJsonID;

}