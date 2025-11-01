package com.qianye.drools.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianye.drools.ApplicationTests;
import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.drl.RuleConstructor;
import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.exception.DroolsExceptionEnum;
import com.qianye.drools.exception.UtilsException;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.UnsupportedEncodingException;
import java.util.List;

@Slf4j
//单元测试中默认事务会回滚,使用注解 @Rollback(false)取消回滚
@Transactional
@RunWith(JUnit4ClassRunner.class)
public class RuleConstructorTest extends ApplicationTests {
    @Resource
    private RuleConstructor ruleConstructor;
    @Resource
    private IDroolsRuleService ruleService;

    /**
     * 测试该租户下所有的规则
     */
    @Test
    public void buildDrlByTenantTest(){
        String tenantId="idsfas23";
        TheadLocalContext.setTenant(tenantId);

        LambdaQueryWrapper<DroolsRule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DroolsRule::getTenantId, TheadLocalContext.getTenant());
        List<DroolsRule> droolsRules = ruleService.list(wrapper);
        for (DroolsRule rule:droolsRules){
            String drlContent = ruleConstructor.buildDrlContent(rule);
            System.out.println(drlContent);
            assertHasNoError(drlContent);
        }

    }

    /**
     * 测试指定规则编译
     */
    @Test
    public void buildDrlByRuleTest(){
        String tenantId="idsfas23";
        String ruleCode="nfhhtrlh";
        TheadLocalContext.setTenant(tenantId);
        String drlContent = ruleConstructor.buildDrlContent(ruleCode);
        System.out.println(drlContent);
        assertHasNoError(drlContent);

    }

    private static void assertHasNoError(String drlContent) {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kfs = kieServices.newKieFileSystem();
        String ruleFileName = TheadLocalContext.getTenant() + System.currentTimeMillis() + ".drl";
        try {
            kfs.write("src/main/resources/com/drools/rules/" + ruleFileName, drlContent.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        KieBuilder kieBuilder = kieServices.newKieBuilder(kfs).buildAll();
        if (!kieBuilder.getResults().getMessages(Message.Level.ERROR).isEmpty()) {
            log.error("规则引擎编译错误:{}", kieBuilder.getResults().getMessages());
            throw new UtilsException(DroolsExceptionEnum.DROOLS_INIT_RULE_FAIL_ERROR);
        }
        System.out.println("grammar build pass");
    }

}
