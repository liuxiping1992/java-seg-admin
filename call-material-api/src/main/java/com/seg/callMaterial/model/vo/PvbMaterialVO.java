package com.seg.callMaterial.model.vo;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * <p>
 * PVB中的总成号VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "PvbMaterialVO对象", description = "PVB中的总成号")
public class PvbMaterialVO implements Serializable {

    private static final long serialVersionUID = 1116348235109952995L;
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty("同步BOM时间")
    private Date upBomTime;

    @ApiModelProperty("同步BOM说明")
    private String upBomDes;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}