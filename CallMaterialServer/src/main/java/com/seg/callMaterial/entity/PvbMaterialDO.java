package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * PVB中的总成号
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-22
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("CallMaterial.call_material_pvb_material")
@ApiModel(value = "PvbMaterialDO对象", description = "PVB中的总成号")
public class PvbMaterialDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableField("id")
    private String id;

    @ApiModelProperty("PVB代码")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("产品总成号码")
    @TableField("material")
    private String material;

    @ApiModelProperty("同步BOM时间")
    @TableField("upBomTime")
    private Date upBomTime;

    @ApiModelProperty("同步BOM说明")
    @TableField("upBomDes")
    private String upBomDes;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
