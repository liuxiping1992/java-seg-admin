package com.seg.callMaterial.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 看板叫料SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-19
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "CallKanbanSearchDTO对象", description = "看板叫料")
public class CallKanbanSearchDTO implements Serializable {

    private static final long serialVersionUID = 8409185872921462854L;
    @ApiModelProperty(value = "uuid")
    private String id;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "状态 1.等待叫料 2.叫料中 3.叫料成功 4.叫料失败")
    private Integer state;

    @ApiModelProperty("叫料方式 1.程序 2.手动")
    private Integer callType;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "开始叫料时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "完成时间")
    private Date doneTime;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}