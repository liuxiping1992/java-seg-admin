package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * PVB库存信息
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-25
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_pvb_stocks")
@ApiModel(value = "PvbStocksDO对象", description = "PVB库存信息")
public class PvbStocksDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("PVB代码")
    @TableField("pvbCode")
    private String pvbCode;

    @ApiModelProperty("零件号码")
    @TableField("component")
    private String component;

    @ApiModelProperty("线边超市库存")
    @TableField("marketStocks")
    private Double marketStocks;

    @ApiModelProperty("PVB库存数")
    @TableField("pvbStocks")
    private Double pvbStocks;

    @ApiModelProperty("单位")
    @TableField("units")
    private String units;


}
