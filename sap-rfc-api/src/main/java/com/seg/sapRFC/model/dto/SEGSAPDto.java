package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SEGSAPDto implements Serializable {

    private static final long serialVersionUID = 6628883040210520275L;

    @ApiModelProperty(value = "密匙")
    String apiKey;

    @ApiModelProperty(value = "SAP")
    SAPFunctionDto sapFunctionDto;
}
