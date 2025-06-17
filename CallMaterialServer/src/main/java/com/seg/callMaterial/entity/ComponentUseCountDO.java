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
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Getter
@Setter
@Builder
@TableName("CallMaterial.call_material_component_use_count")
@ApiModel(value = "ComponentUseCountDO对象", description = "")
public class ComponentUseCountDO implements Serializable {

    private static final long serialVersionUID = 138326407287174855L;

    @ApiModelProperty("ID")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("产线")
    @TableField("lineCode")
    private String lineCode;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;

    @ApiModelProperty("工厂代码")
    @TableField("plant")
    private String plant;

    @ApiModelProperty("PVB代码/供应区域")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("已消耗数量")
    @TableField("useCount")
    private Double useCount;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
