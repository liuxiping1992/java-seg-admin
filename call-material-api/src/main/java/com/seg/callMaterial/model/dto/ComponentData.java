package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComponentData implements Serializable {

    private static final long serialVersionUID = 7002681069806634287L;

    @ApiModelProperty("")
    private String supplyArea;

    @ApiModelProperty("")
    private String material;

    @ApiModelProperty("")
    private String plant;

    @ApiModelProperty("")
    private String whN;

    @ApiModelProperty("")
    private String type;

    @ApiModelProperty("")
    private String storageBin;

    @ApiModelProperty("")
    private String db;

    @ApiModelProperty("")
    private String s;

    @ApiModelProperty("")
    private String stagingInd;
}
