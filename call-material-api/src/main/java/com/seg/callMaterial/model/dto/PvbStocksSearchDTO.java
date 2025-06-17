package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB库存信息SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "PvbStocksSearchDTO对象", description = "PVB库存信息")
public class PvbStocksSearchDTO implements Serializable {

    private static final long serialVersionUID = 6729424679578373669L;
    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "线边超市库存")
    private Double marketStocks;

    @ApiModelProperty(value = "PVB库存数")
    private Double pvbStocks;

    @ApiModelProperty(value = "单位")
    private String units;
}