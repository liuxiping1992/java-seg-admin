package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import io.swagger.annotations.ApiModel;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 *
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-05-22
 */
@Getter
@Setter
@TableName("CallMaterial.call_material_sys_setting")
@ApiModel(value = "SysSettingDO对象", description = "")
public class SysSettingDO implements Serializable {

    private static final long serialVersionUID = 1L;


    @TableId(value = "id", type = IdType.INPUT)
    private String id;

    @TableField("keyValue")
    private String keyValue;

    @TableField("keyName")
    private String keyName;


}
