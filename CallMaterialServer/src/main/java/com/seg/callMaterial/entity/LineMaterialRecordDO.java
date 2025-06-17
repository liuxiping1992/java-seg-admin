package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-02-28
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("CallMaterial.call_material_line_material_record")
@ApiModel(value = "LineMaterialRecordDO对象", description = "产线总成换型记录")
public class LineMaterialRecordDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("产线")
    @TableField("lineCode")
    private String lineCode;

    @ApiModelProperty("产品总成号码")
    @TableField("material")
    private String material;

    @ApiModelProperty("有效物料看板信息缓存表ID")
    @TableField("dataJsonID")
    private String dataJsonID;

    @ApiModelProperty("生产总数")
    @TableField("quantity")
    private Integer quantity;

    @ApiModelProperty("开始生产时间")
    @TableField("startTime")
    private Date startTime;

    @ApiModelProperty("停止生产时间")
    @TableField("stopTime")
    private Date stopTime;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;

}
