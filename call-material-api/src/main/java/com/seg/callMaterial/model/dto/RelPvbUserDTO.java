package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "RelPvbUserDTO对象", description = "")
public class RelPvbUserDTO implements Serializable {

    private static final long serialVersionUID = -5449531836651256764L;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "PVB关联用户ID")
    List<String> systemUserIds = new ArrayList<>();

}