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
@ApiModel("sap返回的bom")
public class SAPZBOMDTO implements Serializable {

    private static final long serialVersionUID = 2065989762388139250L;

    @ApiModelProperty(value = "")
    private Integer STLAN;

    @ApiModelProperty(value = "component 零件号码")
    private String IDNRK;

    @ApiModelProperty(value = "")
    private Integer HISTU;

    @ApiModelProperty(value = "units 单位")
    private String MEINS;

    @ApiModelProperty(value = "数量")
    private String MNGKO;

    @ApiModelProperty(value = "")
    private String POSNR;

    @ApiModelProperty(value = "material 产品总成号码")
    private String MATNR;

}
