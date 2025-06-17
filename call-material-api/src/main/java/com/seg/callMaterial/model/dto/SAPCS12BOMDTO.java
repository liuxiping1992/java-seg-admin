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
@ApiModel("sapCS12返回的bom")
public class SAPCS12BOMDTO implements Serializable {

    private static final long serialVersionUID = 2065989762388139250L;

    @ApiModelProperty(value = "内部表的行索引")
    private Integer INDEX;

    @ApiModelProperty(value = "在类别表内的索引")
    private String TTIDX;

    @ApiModelProperty(value = "层次（在多层 BOM 展开中）")
    private Integer STUFE;

    @ApiModelProperty(value = "工厂")
    private String WERKS;

    @ApiModelProperty(value = "项目号")
    private String POSNR;

    @ApiModelProperty(value = "对象标识")
    private String IDNRK;

    @ApiModelProperty(value = "对象描述")
    private String OJTXP;

    @ApiModelProperty(value = "组件数量")
    private String MENGE;

    @ApiModelProperty(value = "组件计量单位")
    private String MEINS;

    @ApiModelProperty(value = "项目类别")
    private String POSTP;

    @ApiModelProperty(value = "SPT")
    private String SOBSL;

    @ApiModelProperty(value = "生产相关")
    private String SANFE;

    @ApiModelProperty(value = "成本相关")
    private String SANKA;

    @ApiModelProperty(value = "物料状态")
    private String MMSTA;

}
