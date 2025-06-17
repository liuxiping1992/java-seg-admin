package com.seg.callMaterial.model.vo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
                                
/**
* <p>
* VO
* </p>
*
* @author Liu Nanqi
* @since 2024-03-27
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "RelPvbUserVO对象", description = "")
public class RelPvbUserVO implements Serializable {

    private static final long serialVersionUID = -5077376743622965663L;
    @ApiModelProperty(value = "ID")
    private String id;

    @ApiModelProperty(value = "用户服务ID")
    private String systemUserId;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "PVB关联用户ID")
    List<String> systemUserIds = new ArrayList<>();

    @ApiModelProperty(value = "PVB关联用户的详细信息")
    List<MaterialUserVO> materialUserVOs = new ArrayList<>();

}