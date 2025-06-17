package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
    
/**
* <p>
* DTO
* </p>
*
* @author LIU XI PING
* @since 2024-05-07
*/
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ApikeyDTO对象", description = "")
public class ApikeyDTO implements Serializable {

    private static final long serialVersionUID = 9011869668133494373L;

    @ApiModelProperty(value = "名字")
    private String keyName;

    @ApiModelProperty(value = "apiKey的MD5")
    private String apikeyMD5;

}