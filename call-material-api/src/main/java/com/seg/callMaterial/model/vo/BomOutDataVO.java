package com.seg.callMaterial.model.vo;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 整理后的生产bomVO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BomOutDataVO对象", description = "整理后的生产bom")
public class BomOutDataVO implements Serializable {

    private static final long serialVersionUID = -6388439450109385981L;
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