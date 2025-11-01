package com.qianye.drools.model;

import lombok.Data;

@Data
public class EvaluateResult {
    /**
     * 匹配的规则code
     */
    private String ruleCode;
    /**
     * 匹配的规则名称
     */
    private String ruleName;
    /**
     * 匹配的规则结果
     */
    private String result;
}
