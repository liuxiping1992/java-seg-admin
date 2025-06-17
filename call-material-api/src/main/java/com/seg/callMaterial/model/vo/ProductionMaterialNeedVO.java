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
 * VO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ProductionMaterialNeedVO对象", description = "")
public class ProductionMaterialNeedVO implements Serializable {

    private static final long serialVersionUID = -3763428005198099760L;

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "工厂代码")
    private String plant;

    @ApiModelProperty(value = "产线")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty("有效物料看板信息缓存表ID")
    private String dataJsonID;

    @ApiModelProperty(value = "类型 1.程序 2.补偿")
    private Integer type;

    @ApiModelProperty(value = "状态 1.未读 2.已读")
    private Integer state;

    @ApiModelProperty(value = "成品产量")
    private Double quantity;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "成品产量查询的开始时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "成品产量查询的结束时间")
    private Date endTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}