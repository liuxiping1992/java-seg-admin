package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
* <p>
* 看板叫料日志DTO
* </p>
*
* @author Liu Nanqi
* @since 2024-03-19
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "CallKanbanLogDTO对象", description = "看板叫料日志")
public class CallKanbanLogDTO implements Serializable {

    private static final long serialVersionUID = 1484800698259708029L;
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

}