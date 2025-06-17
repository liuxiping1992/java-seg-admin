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
 * @since 2024-02-27
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("CallMaterial.call_material_production_material_need")
@ApiModel(value = "ProductionMaterialNeedDO对象", description = "产品总成需求表")
public class ProductionMaterialNeedDO implements Serializable {

    private static final long serialVersionUID = 5882162838179622440L;

    @ApiModelProperty("ID")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("工厂代码")
    @TableField("plant")
    private String plant;

    @ApiModelProperty("产线")
    @TableField("lineCode")
    private String lineCode;

    @ApiModelProperty("产品总成号码")
    @TableField("material")
    private String material;

    @ApiModelProperty("有效物料看板信息缓存表ID")
    @TableField("dataJsonID")
    private String dataJsonID;

    @ApiModelProperty("类型 1.程序 2.补偿")
    @TableField("type")
    private Integer type;

    @ApiModelProperty("状态 1.未读 2.已读")
    @TableField("state")
    private Integer state;

    @ApiModelProperty("成品产量")
    @TableField("quantity")
    private Double quantity;

    @ApiModelProperty("成品产量查询的开始时间")
    @TableField("startTime")
    private Date startTime;

    @ApiModelProperty("成品产量查询的结束时间")
    @TableField("endTime")
    private Date endTime;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
