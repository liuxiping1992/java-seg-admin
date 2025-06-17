package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * PVB基础信息
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_base_pvb_info")
@ApiModel(value = "BasePvbInfoDO对象", description = "PVB基础信息")
public class BasePvbInfoDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("PVB代码")
    @TableId(value = "pvbCode", type = IdType.INPUT)
    private String pvbCode;

    @ApiModelProperty("产线代码")
    @TableField("lineCode")
    private String lineCode;


}
