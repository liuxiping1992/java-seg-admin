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
import java.util.Date;

/**
 * <p>
 * 看板叫料日志
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_call_kanban_log")
@ApiModel(value = "CallKanbanLogDO对象", description = "看板叫料日志")
public class CallKanbanLogDO implements Serializable {

    private static final long serialVersionUID = -3210812431640523638L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("看板叫料的id")
    @TableField("call_id")
    private String callId;

    @ApiModelProperty("Kanban号")
    @TableField("kanbanCode")
    private String kanbanCode;

    @ApiModelProperty("自定义代码 1.成功 -1.系统运行错误  4&5.叫料不成功")
    @TableField("code")
    private Integer code;

    @ApiModelProperty("SAP反馈信息/运行信息")
    @TableField("msg")
    private String msg;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
