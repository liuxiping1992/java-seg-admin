package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * <p>
 * 看板基础信息
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-01-25
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_base_kanban_info")
@ApiModel(value = "BaseKanbanInfoDO对象", description = "看板基础信息")
public class BaseKanbanInfoDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("Kanban号")
    @TableId(value = "kanbanCode", type = IdType.INPUT)
    private String kanbanCode;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;

    @ApiModelProperty("工厂代码")
    @TableField("plant")
    private String plant;

    @ApiModelProperty("PVB代码")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("数量")
    @TableField("quantity")
    private Double quantity;

    @ApiModelProperty("单位")
    @TableField("units")
    private String units;


}
