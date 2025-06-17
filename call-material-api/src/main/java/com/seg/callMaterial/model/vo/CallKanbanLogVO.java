package com.seg.callMaterial.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 看板叫料日志VO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "CallKanbanLogVO对象", description = "看板叫料日志")
public class CallKanbanLogVO implements Serializable {

    private static final long serialVersionUID = 531755529900037458L;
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

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}