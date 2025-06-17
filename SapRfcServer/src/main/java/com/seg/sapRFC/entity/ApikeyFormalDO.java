package com.seg.sapRFC.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-07
 */
@Getter
@Setter
@TableName("SAPInterface.sap_apikey_formal")
@ApiModel(value = "ApikeyFormalDO对象", description = "")
public class ApikeyFormalDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("名字")
    @TableId(value = "keyName", type = IdType.INPUT)
    private String keyName;

    @ApiModelProperty("apiKey的MD5")
    @TableField("apikeyMD5")
    private String apikeyMD5;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

}
