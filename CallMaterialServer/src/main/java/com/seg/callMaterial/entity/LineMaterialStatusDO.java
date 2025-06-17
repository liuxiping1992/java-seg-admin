package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 产线总成生产状态
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_line_material_status")
@ApiModel(value = "LineMaterialStatusDO对象", description = "产线总成生产状态")
public class LineMaterialStatusDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("产线")
    @TableId(value = "lineCode", type = IdType.INPUT)
    private String lineCode;

    @ApiModelProperty("状态 1.启用生产 2 停止生产")
    @TableField("status")
    private Integer status;

    @ApiModelProperty("产品总成号码")
    @TableField(value = "material", updateStrategy = FieldStrategy.NEVER)
    private String material;

    @ApiModelProperty("有效物料看板信息缓存表ID")
    @TableField(value = "dataJsonID", updateStrategy = FieldStrategy.NEVER)
    private String dataJsonID;

    @ApiModelProperty("开始生产时间")
    @TableField(value = "startProduceTime", updateStrategy = FieldStrategy.NEVER)
    private Date startProduceTime;

    @ApiModelProperty("上次计数结束时间")
    @TableField(value = "stopCalculateTime", updateStrategy = FieldStrategy.NEVER)
    private Date stopCalculateTime;

    @ApiModelProperty("生产总数")
    @TableField(value = "quantity", updateStrategy = FieldStrategy.NEVER)
    private Integer quantity;

    @ApiModelProperty("版本")
    @Version
    @TableField("version")
    private Integer version;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
