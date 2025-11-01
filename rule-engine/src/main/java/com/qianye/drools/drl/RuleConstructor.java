package com.qianye.drools.drl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianye.drools.constant.CommonConstant;
import com.qianye.drools.model.EvaluateResult;
import com.qianye.drools.parser.BaseParser;
import com.qianye.drools.parser.FactorParserFactory;
import com.qianye.drools.parser.ParseTypeEnum;
import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.entity.DroolsAction;
import com.qianye.drools.entity.DroolsAttribute;
import com.qianye.drools.entity.DroolsFactor;
import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.service.IDroolsActionService;
import com.qianye.drools.service.IDroolsAttributeService;
import com.qianye.drools.service.IDroolsFactorService;
import com.qianye.drools.service.IDroolsRuleService;
import com.qianye.drools.util.drool.DroolsUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RuleConstructor {
    private static String SPLITER_AND = "&&";
    private static String SPLITER_OR = "||";
    @Resource
    private IDroolsRuleService ruleService;
    @Resource
    private IDroolsFactorService factorService;
    @Resource
    private IDroolsAttributeService attributeService;
    @Resource
    private IDroolsActionService actionService;

    public String buildDrlContent(DroolsRule droolsRule) {
        return buildCoreDrl(droolsRule);
    }

    public String buildDrlContent(String ruleCode) {
        DroolsRule droolsRule = getDrools(ruleCode);
        return buildCoreDrl(droolsRule);
    }

    public String buildPackageInfo() {
        return this.getClass().getPackage() +
                ".tenant." +
                TheadLocalContext.getTenant() + "\n";
    }

    /**
     * 生成drl核心内容
     *
     * @param droolsRule
     * @return
     */
    @NotNull
    private String buildCoreDrl(DroolsRule droolsRule) {
        StringBuilder drlContent = new StringBuilder();
        //规则名称
        drlContent.append("rule ").append("\"").append(droolsRule.getRuleName()).append("\"").append("\n");
        //规则属性
        drlContent.append(buildAttribute(droolsRule)).append("\n");
        drlContent.append("when\n");

        drlContent.append(buildWhenCondition(droolsRule)).append("\n");
        drlContent.append("then\n").append(constructThen(droolsRule)).append("\n");
        drlContent.append("end");
        return drlContent.toString();
    }

    private String constructThen(DroolsRule droolsRule) {
        LambdaQueryWrapper<DroolsAction> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DroolsAction::getRuleCode, droolsRule.getRuleCode());
        wrapper.eq(DroolsAction::getTenantId, droolsRule.getTenantId());
        DroolsAction action = actionService.getOne(wrapper);
        Assert.notNull(action, "action can not be null");
        StringBuilder builder = new StringBuilder();

        // 匹配的规则id
        builder.append(CommonConstant.RESULT)
                .append(".setRuleCode(")
                .append("\"").append(action.getRuleCode()).append("\"")
                .append(");")
                .append("\n");
        // 规则名称
        builder.append(CommonConstant.RESULT)
                .append(".setRuleName(")
                .append("\"").append(droolsRule.getRuleName()).append("\"")
                .append(");")
                .append("\n");
        // 动作结果
        builder.append(CommonConstant.RESULT)
                .append(".setResult(")
                .append("\"").append(action.getActionResult()).append("\"")
                .append(");")
                .append("\n");

        return builder.toString();
    }

    public String buildGlobal() {
        return "global " + EvaluateResult.class.getSimpleName() + " $evaluateResult";
    }

    public String buildImport(Set<String> packageNames) {
        return packageNames.stream().map(name -> "import " + name).collect(Collectors.joining("\n"));
    }

    public Set<String> findImport(DroolsRule droolsRule) {
        Map<DroolsFactor, BaseParser> parserMap = getParserMap(droolsRule);
        return parserMap.values().stream().map(item -> item.getClass().getName()).collect(Collectors.toSet());

    }

    private String buildAttribute(DroolsRule droolsRule) {
        LambdaQueryWrapper<DroolsAttribute> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DroolsAttribute::getRuleCode, droolsRule.getRuleCode());
        wrapper.eq(DroolsAttribute::getTenantId, TheadLocalContext.getTenant());
        List<DroolsAttribute> attributes = attributeService.list(wrapper);
        return attributes.stream().map(attribute -> "  " + attribute.getAttributeCode() + " " + attribute.getAttributeValue())
                .collect(Collectors.joining("\n"));
    }

    private DroolsRule getDrools(String ruleCode) {
        Assert.notNull(ruleCode, "rule code must be present");
        // 查询规则
        LambdaQueryWrapper<DroolsRule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DroolsRule::getRuleCode, ruleCode);
        wrapper.eq(DroolsRule::getTenantId, TheadLocalContext.getTenant());
        DroolsRule droolsRule = ruleService.getOne(wrapper);
        Assert.notNull(droolsRule, "rulecode is not present");
        return droolsRule;
    }


    /**
     * 构建规则条件表达式
     *
     * @param droolsRule
     * @return
     */
    private String buildWhenCondition(DroolsRule droolsRule) {

        Map<DroolsFactor, BaseParser> factorCode2ParserMap = getParserMap(droolsRule);
        // 解析因子条件
        StringBuilder factorConditions = new StringBuilder((droolsRule.getRuleCondition()));
        for (Map.Entry<DroolsFactor, BaseParser> entry : factorCode2ParserMap.entrySet()) {
            //根据类型找到对应的解析类，拼接出因子表达式
            DroolsFactor droolsFactor = entry.getKey();
            BaseParser baseParser = entry.getValue();
            DroolsUtil.populateParseAttribute(baseParser, droolsFactor.getFactorName(), droolsFactor.getFactorValue(), droolsFactor.getExpress());
            String factorCondition = factorCode2ParserMap.get(droolsFactor).buildAttributeCondition();
            // 将因子code 替换成真正的因子表达式
            factorConditions = new StringBuilder(StringUtils.replace(factorConditions.toString(), droolsFactor.getFactorCode(), factorCondition));

        }
        log.info("rulCode:{} has transfer drl when :{}", droolsRule.getRuleCode(), factorConditions);
        return factorConditions.toString();

    }


    /**
     * 找到每个因子对应的解析类型
     *
     * @param droolsRule
     * @return
     */
    @NotNull
    private Map<DroolsFactor, BaseParser> getParserMap(DroolsRule droolsRule) {
        // 找出该规则下所有的条件因子
        HashSet<String> factorCodes = new HashSet<>();
        factorCodes.addAll(Arrays.asList(StringUtils.split(droolsRule.getRuleCondition(), SPLITER_AND)));
        factorCodes.addAll(Arrays.asList(StringUtils.split(droolsRule.getRuleCondition(), SPLITER_OR)));
        // 根据规则条件 找出对应的因子列表
        LambdaQueryWrapper<DroolsFactor> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.in(DroolsFactor::getFactorCode, factorCodes);
        queryWrapper.eq(DroolsFactor::getRuleCode, droolsRule.getRuleCode());
        queryWrapper.eq(DroolsFactor::getTenantId, TheadLocalContext.getTenant());

        List<DroolsFactor> list = factorService.list(queryWrapper);
        return list
                .stream()
                .collect(Collectors.toMap(factor -> factor,
                        factor -> FactorParserFactory.findParserByFactoryType(ParseTypeEnum.valueOf(factor.getType()))));
    }
}
