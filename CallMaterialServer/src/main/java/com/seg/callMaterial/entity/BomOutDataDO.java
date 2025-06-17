package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 整理后的生产bom
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@TableName("CallMaterial.call_material_bom_out_data")
@ApiModel(value = "BomOutDataDO对象", description = "整理后的生产bom")
public class BomOutDataDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("产品总成号码")
    @TableField("material")
    private String material;

    @ApiModelProperty(value = "工厂代码")
    @TableField("plant")
    private String plant;

    @ApiModelProperty("数量")
    @TableField("quantity")
    private Double quantity;

    @ApiModelProperty("单位")
    @TableField("units")
    private String units;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;


}
