package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB基础信息SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BasePvbInfoSearchDTO对象", description = "PVB基础信息")
public class BasePvbInfoSearchDTO implements Serializable {

    private static final long serialVersionUID = -2562460679258806608L;
    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;
}