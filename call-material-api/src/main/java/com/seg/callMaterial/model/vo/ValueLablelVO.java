package com.seg.callMaterial.model.vo;


import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ValueLablelVO对象", description = "")
public class ValueLablelVO implements Serializable {


    private static final long serialVersionUID = 6342566187801382685L;

    @ApiModelProperty(value = "值")
    private String value;

    @ApiModelProperty(value = "标题")
    private String label;

    @ApiModelProperty(value = "子集")
    private List<ValueLablelVO> children;

    public void addChildren(ValueLablelVO children) {
        if(ObjectUtil.isEmpty(this.children)){
            this.children = new ArrayList<>();
        }
        this.children.add(children);
    }
}
