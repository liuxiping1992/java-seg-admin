package com.seg.callMaterial.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("【IPageNumDTO】分页查询时必须要的属性")
public class IPageNumDTO implements Serializable {

    private static final long serialVersionUID = -8544418069152758858L;

    @ApiModelProperty("第几页")
    private Integer pageNum;

    @ApiModelProperty("每页的个数")
    private Integer pageSize;
}

