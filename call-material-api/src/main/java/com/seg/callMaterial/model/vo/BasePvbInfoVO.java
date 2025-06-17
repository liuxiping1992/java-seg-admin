package com.seg.callMaterial.model.vo;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB基础信息VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "BasePvbInfoVO对象", description = "PVB基础信息")
public class BasePvbInfoVO implements Serializable {

    private static final long serialVersionUID = -3472777643989179779L;
    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

}