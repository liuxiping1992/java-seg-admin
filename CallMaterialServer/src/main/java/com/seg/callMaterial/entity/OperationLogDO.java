package com.seg.callMaterial.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 操作日志
 * </p>
 *
 * @author LIU XI PING
 * @since 2024-01-18
 */
@Getter
@Setter
  @TableName("CallMaterial.call_material_operation_log")
@ApiModel(value = "OperationLogDO对象", description = "操作日志")
public class OperationLogDO implements Serializable {

	private static final long serialVersionUID = 1L;

  	@ApiModelProperty("id")
    @TableId(value = "id", type = IdType.ASSIGN_UUID)
  	private String id;

  	@ApiModelProperty("ip地址")
  	@TableField("ip")
	private String ip;

  	@ApiModelProperty("请求地址")
  	@TableField("requestUrl")
	private String requestUrl;

  	@ApiModelProperty("执行的方法")
  	@TableField("method")
	private String method;

  	@ApiModelProperty("操作结果")
  	@TableField("result")
	private String result;

  	@ApiModelProperty("请求参数")
  	@TableField("parameter")
	private String parameter;

  	@ApiModelProperty("返回值")
  	@TableField("resultValue")
	private String resultValue;

  	@ApiModelProperty("错误信息")
  	@TableField("exString")
	private String exString;

  	@ApiModelProperty("日志描述")
  	@TableField("content")
	private String content;

  	@ApiModelProperty("备注")
  	@TableField("notes")
	private String notes;

  	@ApiModelProperty("操作者")
  	@TableField("userName")
	private String userName;

  	@ApiModelProperty("创建时间")
  	@TableField("createTime")
	private Date createTime = new Date();


}
