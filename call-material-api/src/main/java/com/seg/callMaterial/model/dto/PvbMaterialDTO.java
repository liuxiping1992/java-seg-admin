package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB中的总成号DTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "PvbMaterialDTO对象", description = "PVB中的总成号")
public class PvbMaterialDTO implements Serializable {

    private static final long serialVersionUID = 3714516506144111680L;
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

}