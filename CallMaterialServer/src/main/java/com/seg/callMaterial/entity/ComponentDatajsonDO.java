package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 有效物料看板信息缓存表
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-03-07
 */
@Getter
@Setter
@Builder
@TableName("CallMaterial.call_material_component_dataJson")
@ApiModel(value = "ComponentDatajsonDO对象", description = "有效物料看板信息缓存表")
public class ComponentDatajsonDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    @ApiModelProperty("有效物料看板信息缓存")
    @TableField("dataJson")
    private String dataJson;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
