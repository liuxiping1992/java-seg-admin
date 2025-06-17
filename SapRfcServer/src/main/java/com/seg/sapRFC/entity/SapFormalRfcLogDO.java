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
 * 操作日志
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-08
 */
@Getter
@Setter
@TableName("SAPInterface.sap_formal_rfc_log")
@ApiModel(value = "SapFormalRfcLogDO对象", description = "RFC操作日志")
public class SapFormalRfcLogDO implements Serializable {

    private static final long serialVersionUID = -4404364649744013736L;

    @ApiModelProperty("主键ID")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("keyName")
    @TableField("keyName")
    private String keyName;

    @ApiModelProperty("SAP接口名")
    @TableField("functionName")
    private String functionName;

    @ApiModelProperty("状态")
    @TableField("status")
    private Integer status;

    @ApiModelProperty("SAP参数")
    @TableField("params")
    private String params;

    @ApiModelProperty("SAP结果")
    @TableField("result")
    private String result;

    @ApiModelProperty("错误信息")
    @TableField("exString")
    private String exString;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;


}
