package com.qianye.drools.vo;

import lombok.Data;

@Data
public class RuleConditionExpressVo {
    /**
     * {A} && {B} &&({C} || {D})
     */
    private String ruleCondition;

}
