package com.seg.callMaterial.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "控制台数据对象", description = "看板状态")
public class KanBanStatusVO implements Serializable {
    private static final long serialVersionUID = 1114933799049784238L;


    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "上次运行时间")
    private Date lastRunTime;

    @ApiModelProperty(value = "剩余看板")
    private Integer remainingKanban;

    @ApiModelProperty(value = "本线剩余看板")
    private Integer lineRemainingKanban;

}
