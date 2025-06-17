package com.seg.callMaterial.model.dto;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * <p>
 * 过滤掉的物料SearchDTO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "FilterBomDataSearchDTO对象", description = "过滤掉的物料")
public class FilterBomDataSearchDTO implements Serializable {

    private static final long serialVersionUID = 1634963970630989895L;
    @ApiModelProperty(value = "ID")
    private String id;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "是否生效 0.不生效 1.生效")
    private Integer active;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}