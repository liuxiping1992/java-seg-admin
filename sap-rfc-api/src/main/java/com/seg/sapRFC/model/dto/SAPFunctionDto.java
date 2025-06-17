package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SAPFunctionDto implements Serializable {

    private static final long serialVersionUID = 2932514047299203585L;

    @ApiModelProperty(value = "方法名")
    private String functionName;

    @ApiModelProperty(value = "入参的MAP")
    Map<String, String> inputParamMap;

    @ApiModelProperty(value = "入参Table的MAP")
    Map<String, Map<String, String>> inputTableMap;



    Map<String, List<String>> outputTableMap;

    List<String> outputParamNameList;
}
