package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * SearchDTO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-03-27
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "RelPvbUserSearchDTO对象", description = "")
public class RelPvbUserSearchDTO implements Serializable {

    private static final long serialVersionUID = -7071098491129356855L;
    @ApiModelProperty(value = "ID")
    private String id;

    @ApiModelProperty(value = "用户服务ID")
    private String systemUserId;

    @ApiModelProperty(value = "PVB代码")
    private String pvbCode;

    @ApiModelProperty(value = "产线代码")
    private String lineCode;

    @ApiModelProperty("查询创建开始时间")
    private String startCreateTime;
    @ApiModelProperty("查询创建结束时间")
    private String endCreateTime;
}