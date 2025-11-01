package com.qianye.drools.vo;

import lombok.Data;

import java.util.List;

@Data
public class RuleVo {
    /**
     * 名称
     */
    private String ruleName;
    private String ruleCode;
    /**
     * 属性
     */
    private List<DroolsAttributeVo> attributes;

     /**
     * {A} && {B} &&({C} || {D})
     */
    private String ruleCondition;
    /**
     * 执行动作
     */
    private List<ActionVo> action;
}
