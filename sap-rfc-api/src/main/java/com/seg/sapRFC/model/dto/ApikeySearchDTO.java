package com.seg.sapRFC.model.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
    
/**
* <p>
* SearchDTO
* </p>
*
* @author LIU XI PING
* @since 2024-05-07
*/
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "ApikeySearchDTO对象", description = "")
public class ApikeySearchDTO implements Serializable {

    private static final long serialVersionUID = -2969529483957691022L;

    @ApiModelProperty(value = "名字")
    private String keyName;
}