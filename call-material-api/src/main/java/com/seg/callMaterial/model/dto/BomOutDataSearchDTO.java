package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 整理后的生产bomSearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BomOutDataSearchDTO对象", description = "整理后的生产bom")
public class BomOutDataSearchDTO implements Serializable {

    private static final long serialVersionUID = 880628659766199949L;
    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "数量")
    private Double quantity;

    @ApiModelProperty(value = "单位")
    private String units;

    @ApiModelProperty(value = "零件号码")
    private String component;

}