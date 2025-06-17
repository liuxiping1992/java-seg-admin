package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "LineMaterialRecordDTO对象", description = "产线总成换型记录")
public class LineMaterialRecordDTO implements Serializable {

    private static final long serialVersionUID = -8804172117049060006L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存表ID")
    private String dataJsonID;

    @ApiModelProperty("开始生产时间")
    private Date startTime;

    @ApiModelProperty("停止生产时间")
    private Date stopTime;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    private Date updateTime;
}