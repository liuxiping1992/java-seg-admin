package com.seg.callMaterial.model.vo;

import java.io.Serializable;
import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * <p>
 * 过滤掉的物料VO
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-24
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "FilterBomDataVO对象", description = "过滤掉的物料")
public class FilterBomDataVO implements Serializable {

    private static final long serialVersionUID = 4118014068187030012L;

    @ApiModelProperty(value = "ID")
    private String id;

    @ApiModelProperty(value = "零件号码")
    private String component;

    @ApiModelProperty(value = "产品总成号码")
    private String material;

    @ApiModelProperty(value = "是否生效 0.不生效 1.生效")
    private Integer active;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

}