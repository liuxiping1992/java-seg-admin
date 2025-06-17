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
@ApiModel(value = "PvbStockData对象", description = "读取文件的对象")
public class PvbStockData implements Serializable {

    private static final long serialVersionUID = 1473440487576793769L;


    @ApiModelProperty("")
    private String sLoc;

    @ApiModelProperty("")
    private String typ;

    @ApiModelProperty("PVB代码")
    private String storBin;

    @ApiModelProperty("零件号码")
    private String material;

    @ApiModelProperty("")
    private String materialDescription;

    @ApiModelProperty("")
    private String batch;

    @ApiModelProperty("")
    private String quant;

    @ApiModelProperty("PVB库存数")
    private double availStck;

    @ApiModelProperty("单位")
    private String bUn;

    @ApiModelProperty("")
    private String lastMvmnt;


}
