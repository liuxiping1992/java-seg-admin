package com.seg.callMaterial.entity;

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
 * @author Liu Nanqi
 * @since 2024-04-10
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_material_user")
@ApiModel(value = "MaterialUserDO对象", description = "自动叫料用户")
public class MaterialUserDO implements Serializable {

    private static final long serialVersionUID = -3170403849633432335L;
    @ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
    private String id;

    @ApiModelProperty("用户登录名")
    @TableField("userName")
    private String userName;

    @ApiModelProperty("用户工号")
    @TableField("userId")
    private Integer userId;

    @ApiModelProperty("用户姓名")
    @TableField("userFullName")
    private String userFullName;

    @ApiModelProperty("电子邮箱")
    @TableField("email")
    private String email;

    @ApiModelProperty("联系电话")
    @TableField("phoneNumber")
    private String phoneNumber;

    @ApiModelProperty("住址")
    @TableField("address")
    private String address;

    @ApiModelProperty("用户类型")
    @TableField("type")
    private String type;

    @ApiModelProperty("用户状态：0 正常（默认） 1已删除 其他数字 其他状态")
    @TableField("status")
    private Integer status;

    @ApiModelProperty("创建时间")
    @TableField("createTime")
    private Date createTime;

    @ApiModelProperty("更新时间")
    @TableField("updateTime")
    private Date updateTime;

    @ApiModelProperty("用户登陆密码")
    @TableField("password")
    private String password;

    @ApiModelProperty("部门编码")
    @TableField("deptCode")
    private String deptCode;

    @ApiModelProperty("部门名称")
    @TableField("deptName")
    private String deptName;

    @ApiModelProperty("成本中心")
    @TableField("costCenter")
    private String costCenter;

    @ApiModelProperty("证件号")
    @TableField("zjhm")
    private String zjhm;

    @ApiModelProperty("员工类别")
    @TableField("leibie")
    private String leibie;

    @ApiModelProperty("入职日期")
    @TableField("joinDate")
    private Date joinDate;


}
