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
 * @since 2024-05-09
 */
@Getter
@Setter
@TableName("SAPInterface.sap_formal_func_search")
@ApiModel(value = "SapFormalFuncSearchDO对象", description = "SAP接口搜索同步到本地")
public class SapFormalFuncSearchDO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("HOST")
    @TableField("host")
    private String host;

    @ApiModelProperty("APPL")
    @TableField("appl")
    private String appl;

    @ApiModelProperty("STEXT")
    @TableField("stext")
    private String stext;

    @ApiModelProperty("GROUPNAME")
    @TableField("groupName")
    private String groupName;

    @ApiModelProperty("FUNCNAME")
    @TableField("funcname")
    private String funcname;

    @ApiModelProperty("探测出来的接口参数")
    @TableField("params")
    private String params;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;


}
