package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 整理后的生产bomDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BomOutDataDTO对象", description = "整理后的生产bom")
public class BomOutDataDTO implements Serializable {

    private static final long serialVersionUID = -5259318893765113002L;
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