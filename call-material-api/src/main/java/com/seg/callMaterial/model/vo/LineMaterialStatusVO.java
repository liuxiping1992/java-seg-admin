package com.seg.callMaterial.model.vo;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * <p>
 * 产线总成生产状态VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "LineMaterialStatusVO对象", description = "产线总成生产状态")
public class LineMaterialStatusVO implements Serializable {

    private static final long serialVersionUID = -7033429469172012448L;
    @ApiModelProperty(value = "产线")
    private String lineCode;

    @ApiModelProperty(value = "状态 1.启用生产 2 停止生产")
    private Integer status;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "有效物料看板信息缓存表ID")
    private String dataJsonID;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "开始生产时间")
    private Date startProduceTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "上次计数结束时间")
    private Date stopCalculateTime;

    @ApiModelProperty(value = "生产总数")
    private Integer quantity;

    @ApiModelProperty(value = "版本")
    private Integer version;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}