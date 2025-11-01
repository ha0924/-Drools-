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
 * 属性表
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Getter
@Setter
  @TableName("drools_attribute")
@ApiModel(value = "DroolsAttribute对象", description = "属性表")
public class DroolsAttribute implements Serializable {

    private static final long serialVersionUID = 1L;

      @ApiModelProperty("主键")
        @TableId(value = "id", type = IdType.AUTO)
      private Integer id;

      @ApiModelProperty("租户id")
      private String tenantId;

      @ApiModelProperty("规则code")
      private String ruleCode;

      @ApiModelProperty("属性code")
      private String attributeCode;

      @ApiModelProperty("属性值")
      private String attributeValue;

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
