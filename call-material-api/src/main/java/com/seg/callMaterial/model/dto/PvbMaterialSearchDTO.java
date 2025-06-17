package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB中的总成号SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "PvbMaterialSearchDTO对象", description = "PVB中的总成号")
public class PvbMaterialSearchDTO implements Serializable {

    private static final long serialVersionUID = -3290008624735049784L;
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}