package com.seg.sapRFC.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.util.Date;
    
/**
* <p>
* VO
* </p>
*
* @author LIU XI PING
* @since 2024-05-07
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ApikeyVO对象", description = "")
public class ApikeyVO implements Serializable {

    private static final long serialVersionUID = -5827781687947537617L;

    @ApiModelProperty(value = "名字")
    private String keyName;

    @ApiModelProperty(value = "apiKey")
    private String apikey;

    @ApiModelProperty(value = "apikeyMD5")
    private String apikeyMD5;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

}