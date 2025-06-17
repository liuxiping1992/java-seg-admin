package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 过滤掉的物料
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_filter_bom_data")
@ApiModel(value = "FilterBomDataDO对象", description = "过滤掉的物料")
public class FilterBomDataDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("ID")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;

    @ApiModelProperty("产品总成号码")
    @TableField("material")
    private String material;

    @ApiModelProperty("是否生效 0.不生效 1.生效")
    @TableField("active")
    private Integer active;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
