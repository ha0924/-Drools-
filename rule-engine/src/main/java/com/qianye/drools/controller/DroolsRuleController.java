package com.qianye.drools.controller;

import com.qianye.drools.entity.DroolsAttribute;
import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.service.IDroolsRuleService;
import com.qianye.drools.vo.DroolsAttributeVo;
import com.qianye.drools.vo.RuleVo;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 规则表 前端控制器
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@RestController
@RequestMapping("/drools-rule")
public class DroolsRuleController {
    @Resource
    private IDroolsRuleService ruleService;

    @GetMapping()
    public List<DroolsRule> listRules() {
        List<DroolsRule> list = ruleService.list();
        return list;
    }

    @PostMapping
    public List<DroolsRule> createRules(@RequestBody RuleVo ruleVo) {
        List<DroolsAttributeVo> attributeVo = ruleVo.getAttributes();
        for (DroolsAttributeVo attribute : attributeVo) {
            DroolsAttribute droolsAttribute = new DroolsAttribute();
            droolsAttribute.setAttributeCode(attribute.getAttributeName().name());
            droolsAttribute.setAttributeValue(attribute.getAttributeValue());
            droolsAttribute.setRuleCode(ruleVo.getRuleCode());
        }


        List<DroolsRule> list = ruleService.list();
        return list;
    }
}
