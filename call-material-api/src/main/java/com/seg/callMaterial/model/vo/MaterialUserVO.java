package com.seg.callMaterial.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * VO
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-04-10
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "MaterialUserVO对象", description = "")
public class MaterialUserVO implements Serializable {

    private static final long serialVersionUID = -7879147687709021391L;
    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "用户登录名")
    private String userName;

    @ApiModelProperty(value = "用户工号")
    private Integer userId;

    @ApiModelProperty(value = "用户姓名")
    private String userFullName;

    @ApiModelProperty(value = "电子邮箱")
    private String email;

    @ApiModelProperty(value = "联系电话")
    private String phoneNumber;

    @ApiModelProperty(value = "住址")
    private String address;

    @ApiModelProperty(value = "用户类型")
    private String type;

    @ApiModelProperty(value = "用户状态：0 正常（默认） 1已删除 其他数字 其他状态")
    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    @ApiModelProperty(value = "用户登陆密码")
    private String password;

    @ApiModelProperty(value = "部门编码")
    private String deptCode;

    @ApiModelProperty(value = "部门名称")
    private String deptName;

    @ApiModelProperty(value = "成本中心")
    private String costCenter;

    @ApiModelProperty(value = "证件号")
    private String zjhm;

    @ApiModelProperty(value = "员工类别")
    private String leibie;

    @ApiModelProperty(value = "入职日期")
    private Date joinDate;

}