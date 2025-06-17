package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BasePvbInfoSapDTO对象", description = "SAP看板剩余数量信息")
public class BasePvbInfoSapDTO  implements Serializable {
    private static final long serialVersionUID = -8386087692965420519L;

    @ApiModelProperty(value = "零件号码")
    private String MATNR;

    @ApiModelProperty(value = "工厂代码")
    private String WERKS;

    private String LQNUM;

    @ApiModelProperty(value = "剩余数量")
    private Double VERME;

    private String LGNUM;
}
