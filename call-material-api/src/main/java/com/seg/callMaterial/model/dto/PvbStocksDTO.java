package com.seg.callMaterial.model.dto;

import java.io.Serializable;
            import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
                                        
/**
* <p>
* PVB库存信息DTO
* </p>
*
* @author LIU XI PING
* @since 2024-01-25
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "PvbStocksDTO对象", description = "PVB库存信息")
public class PvbStocksDTO implements Serializable {

    private static final long serialVersionUID = 4439983345096329610L;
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