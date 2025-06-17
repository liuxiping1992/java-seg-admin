package com.seg.callMaterial.model.dto;


import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MaterialData implements Serializable {

    private static final long serialVersionUID = 4445240168823775020L;

    @ApiModelProperty("工厂")
    private String plant;

    @ApiModelProperty("产品总成号码")
    private String material;

    @ApiModelProperty("位置号")
    private String item;

    @ApiModelProperty("")
    private String t;

    @ApiModelProperty("零件号码")
    private String component;

    @ApiModelProperty("数量")
    private double quantity;

    @ApiModelProperty("单位")
    private String units;

    @ApiModelProperty("采购类型") //X可采购可自制，E代表自制总成，E50虚拟装配总成，F供应商处购买的采购件，F30供应商处购买的外包总成件，也就是说F30件下面还有F采购件的存在
    private String b;

    @ApiModelProperty("变更号码")
    private String changeNo;

    @ApiModelProperty("生产相关")
    private String prod;

    @ApiModelProperty("不知道是什么含义,推测可能跟是否是可选件相关")
    private String a;

    @ApiModelProperty("可选件百分比")
    private String usagePr;

    @ApiModelProperty("可选组")
    private String cs;

    @ApiModelProperty("成本中心")
    private String profitCtr;

    @ApiModelProperty("特殊类型")
    private String spt;

    @ApiModelProperty("零件主状态")
    private String tf;

    @ApiModelProperty("工厂状态")
    private String gys;

    @ApiModelProperty("产品总成的采购类型")
    private String procType;

}
