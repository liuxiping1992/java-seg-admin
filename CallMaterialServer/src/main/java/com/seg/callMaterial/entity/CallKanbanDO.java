package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@Builder
@TableName("CallMaterial.call_material_call_kanban")
@ApiModel(value = "CallKanbanDO对象", description = "看板叫料")
public class CallKanbanDO implements Serializable {
    private static final long serialVersionUID = 3721989894823949380L;
    @ApiModelProperty("ID")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;

    @ApiModelProperty("工厂代码")
    @TableField("plant")
    private String plant;

    @ApiModelProperty("PVB代码")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("状态 1.等待叫料 2.叫料中 3.叫料成功 4.叫料失败")
    @TableField("state")
    private Integer state;

    @ApiModelProperty("叫料方式 1.程序 2.手动")
    @TableField("callType")
    private Integer callType;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("开始叫料时间")
    @TableField(value = "startTime", updateStrategy = FieldStrategy.NEVER)
    private Date startTime;

    @ApiModelProperty("完成时间")
    @TableField(value = "doneTime", updateStrategy = FieldStrategy.NEVER)
    private Date doneTime;
}
