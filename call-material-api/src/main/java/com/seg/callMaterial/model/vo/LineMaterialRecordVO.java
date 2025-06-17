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
 * @since 2024-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "LineMaterialRecordVO对象", description = "产线总成换型记录")
public class LineMaterialRecordVO implements Serializable {

    private static final long serialVersionUID = 9097879694835804341L;


    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存表ID")
    private String dataJsonID;

    @ApiModelProperty(value = "生产总数")
    private Integer quantity;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty("开始生产时间")
    private Date startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty("停止生产时间")
    private Date stopTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}