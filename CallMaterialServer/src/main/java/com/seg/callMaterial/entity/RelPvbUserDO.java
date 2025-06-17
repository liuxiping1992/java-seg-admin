package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
@Getter
@Setter
@Builder
@TableName("CallMaterial.call_material_rel_pvb_user")
@ApiModel(value = "RelPvbUserDO对象", description = "PVB和自动叫料用户的关联")
public class RelPvbUserDO implements Serializable {

    private static final long serialVersionUID = 3647734463692664921L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("用户服务ID")
    @TableField("systemUserId")
    private String systemUserId;

    @ApiModelProperty("PVB代码")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("产线代码")
    @TableField("lineCode")
    private String lineCode;


}
