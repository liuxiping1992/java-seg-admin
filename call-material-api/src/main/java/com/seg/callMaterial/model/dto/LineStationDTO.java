package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LineStationDTO implements Serializable {
    private static final long serialVersionUID = 1894485442800005878L;

    @ApiModelProperty("产线代码")
    private String lineCode;
    @ApiModelProperty("产线")
    private String line;
    @ApiModelProperty("设备")
    private String station;
    @ApiModelProperty("节点")
    private String statIdx;
}
