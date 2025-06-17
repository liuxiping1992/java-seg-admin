package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB基础信息DTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BasePvbInfoDTO对象", description = "PVB基础信息")
public class BasePvbInfoDTO implements Serializable {

    private static final long serialVersionUID = 1962328746277858106L;
    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

}