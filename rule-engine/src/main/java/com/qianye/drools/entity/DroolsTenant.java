package com.qianye.drools.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 租户表
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Getter
@Setter
  @TableName("drools_tenant")
@ApiModel(value = "DroolsTenant对象", description = "租户表")
public class DroolsTenant implements Serializable {

    private static final long serialVersionUID = 1L;

      @ApiModelProperty("主键")
        @TableId(value = "id", type = IdType.AUTO)
      private Integer id;

      @ApiModelProperty("租户id")
      private String tenantId;

      @ApiModelProperty("租户名称")
      private String tenantName;

      @ApiModelProperty("公钥")
      private String accessKey;

      @ApiModelProperty("密钥")
      private String secretKey;

      @ApiModelProperty("创建时间")
      private Date createTime;

      @ApiModelProperty("更新时间")
      private Date updateTime;

      @ApiModelProperty("数据状态")
      private Integer status;

      @ApiModelProperty("创建者")
      private String creator;

      @ApiModelProperty("更新者")
      private String updater;


}
