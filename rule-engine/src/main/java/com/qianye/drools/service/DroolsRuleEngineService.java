package com.qianye.drools.service;


import com.qianye.drools.model.EvaluateResult;
import com.qianye.drools.model.RuleFactObject;

/**
 * 描述：
 * CLASSPATH: com.sky.bluesky.service.DroolsRuleEngineService
 * VERSION:   1.0
 */
public interface DroolsRuleEngineService {

    /**
     * <p>
     * 方法说明: 规则引擎执行方法
     *
     * @param ruleExecutionObject facr对象信息
     */
    EvaluateResult execute(RuleFactObject ruleExecutionObject);

    /**
     * 拼接drools语句
     * @param tenantId
     * @return
     */
    String queryRuleAndGenerateDrl(String tenantId);
}
