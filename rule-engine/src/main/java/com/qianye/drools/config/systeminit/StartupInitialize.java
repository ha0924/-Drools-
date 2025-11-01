package com.qianye.drools.config.systeminit;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.service.DroolsRuleEngineService;
import com.qianye.drools.service.IDroolsRuleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 描述：系统启动初始化数据类
 */
@Slf4j
@Component
public class StartupInitialize implements ApplicationRunner {
    @Resource
    private DroolsRuleEngineService droolsRuleEngineService;
    @Resource
    private IDroolsRuleService droolsRuleService;
    @Override
    public void run(ApplicationArguments args) throws Exception {
        // 预编译热点规则
        Set<String> tenants = droolsRuleService.list(new LambdaQueryWrapper<>())
                .stream().map(DroolsRule::getTenantId).collect(Collectors.toSet());
        for (String tenant:tenants) {
            TheadLocalContext.setTenant(tenant);
            droolsRuleEngineService.queryRuleAndGenerateDrl(tenant);
            TheadLocalContext.clearTenant();
        }
    }
}
