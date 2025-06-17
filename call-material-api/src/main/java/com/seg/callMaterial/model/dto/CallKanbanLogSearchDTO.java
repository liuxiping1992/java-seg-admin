package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 看板叫料日志SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "CallKanbanLogSearchDTO对象", description = "看板叫料日志")
public class CallKanbanLogSearchDTO implements Serializable {

    private static final long serialVersionUID = -8876839172217597418L;
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "看板叫料的id")
    private String callId;

    @ApiModelProperty(value = "Kanban号")
    private String kanbanCode;

    @ApiModelProperty(value = "自定义代码 1.成功 -1.系统运行错误  4&5.叫料不成功")
    private Integer code;

    @ApiModelProperty(value = "SAP反馈信息/运行信息")
    private String msg;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}