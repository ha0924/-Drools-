package com.qianye.drools.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qianye.drools.cache.CacheClient;
import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.drl.RuleConstructor;
import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.exception.DroolsExceptionEnum;
import com.qianye.drools.exception.ServiceException;
import com.qianye.drools.exception.UtilsException;
import com.qianye.drools.listener.AgendaCallBackEventListener;
import com.qianye.drools.model.EvaluateResult;
import com.qianye.drools.service.*;
import com.qianye.drools.model.RuleFactObject;
import com.qianye.drools.util.drool.DroolsUtil;
import org.apache.commons.lang3.StringUtils;
import org.drools.core.base.RuleNameStartsWithAgendaFilter;
import org.drools.core.event.DebugRuleRuntimeEventListener;
import org.kie.api.KieBase;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import static com.qianye.drools.constant.CommonConstant.RESULT;

@Service
@Transactional
public class DroolsRuleEngineServiceImpl implements DroolsRuleEngineService {
    private static Map<String, KieBase> ruleMap = new ConcurrentHashMap<>();
    private Logger logger = LoggerFactory.getLogger(DroolsRuleEngineServiceImpl.class);

    @Resource
    private IDroolsRuleService ruleService;
    @Resource
    private RuleConstructor ruleConstructor;
    @Resource
    private KieServices kieServices;
    @Resource
    CacheClient cacheClient;

    //换行符
    private static final String LINE_SEPARATOR = System.getProperty("line.separator");

    /**
     * <p>
     * 方法说明: 规则引擎执行方法
     *
     * @param ruleExecutionObject fact对象信息
     */
    @Override
    public EvaluateResult execute(RuleFactObject ruleExecutionObject) {
        try {
            //获取ksession
            String scene = TheadLocalContext.getTenant();
            KieSession kieSession = getDrlSessionInCache(scene);
            if (kieSession == null) {
                //重新编译规则，然后执行
                String drlContent = queryRuleAndGenerateDrl(scene);
                DroolsUtil.getInstance().compileDrlRule(Arrays.asList(drlContent));
                kieSession = getKieSession();
            }
            kieSession.addEventListener(new DebugRuleRuntimeEventListener());
            kieSession.addEventListener(new AgendaCallBackEventListener());
            return this.executeRuleEngine(kieSession, ruleExecutionObject, scene);
        } catch (Exception e) {
            logger.error("规则引擎执行出错:", e);
            throw new ServiceException(DroolsExceptionEnum.DROOLS_EXECUTE_FAIL_ERROR);
        }
    }

    public KieSession getDrlSessionInCache(final String scene) {
        try {
            KieBase kbase = ruleMap.get(scene);
            if (kbase == null) {
                return null;
            } else {
                return kbase.newKieSession();
            }
        } catch (Exception e) {
            logger.error("获取 KieBase 信息错误:{}", e);
            throw new UtilsException(DroolsExceptionEnum.DROOLS_UTIL_INIT_FAIL_ERROR);
        }
    }

    private KieSession getKieSession() {
        KieContainer kieContainer = kieServices.newKieContainer(kieServices.getRepository().getDefaultReleaseId());
        KieBase kBase = kieContainer.getKieBase();
        //放入缓存
        ruleMap.put(TheadLocalContext.getTenant(), kBase);
        KieSession kieSession = kBase.newKieSession();
        return kieSession;
    }

    /**
     * <p>
     * 方法说明: 规则执行方法
     *
     * @param session             会话
     * @param ruleExecutionObject 参数
     * @param scene               场景
     */
    private EvaluateResult executeRuleEngine(KieSession session, RuleFactObject ruleExecutionObject, final String scene) {
        try {
            // 1.插入全局对象,也是返回对象
            EvaluateResult evaluateResult = new EvaluateResult();
            session.setGlobal(RESULT, evaluateResult);
            // 2.插入fact对象
            List<Object> factObjectList = ruleExecutionObject.getFactObjectList();
            for (Object o : factObjectList) {
                logger.info(LINE_SEPARATOR, "插入Fact对象：{}", o.getClass().getName());
                session.insert(o);
            }
            // 2.2将 ruleExecutionObject 也插入到规则中，回调使用
            session.insert(ruleExecutionObject);
            //执行规则
            //1,是否全部执行
            if (ruleExecutionObject.isExecuteAll()) {
                session.fireAllRules();
            } else {
                //2,执行以 ruleExecutionObject里规则名开头的规则
                session.fireAllRules(new RuleNameStartsWithAgendaFilter(ruleExecutionObject.getRuleName()));
            }

            return evaluateResult;
        } catch (Exception e) {
            logger.error("规则引擎执行出错:", e);
            throw new ServiceException(DroolsExceptionEnum.DROOLS_EXECUTE_FAIL_ERROR);
        } finally {
            //释放资源
            session.dispose();
        }
    }



    /**
     * <p>
     * 方法说明: 拼接drools语句
     */
    public String queryRuleAndGenerateDrl(String tenantId) {
        String value = cacheClient.get(tenantId, String.class);
        //优先从缓存读取，避免生成drl的时间过长
        if (StringUtils.isNotEmpty(value)){
            return value;
        }
        LambdaQueryWrapper<DroolsRule> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DroolsRule::getTenantId, tenantId);
        List<DroolsRule> droolsRules = ruleService.list(wrapper);

        Set<String> importSet = new HashSet<>(10);
        List<String> drls = new ArrayList<>();
        for (DroolsRule rule : droolsRules) {
            importSet.addAll(ruleConstructor.findImport(rule));
            drls.add(ruleConstructor.buildDrlContent(rule.getRuleCode()));
        }
        importSet.add(EvaluateResult.class.getName());
        StringBuilder drlFileContent = new StringBuilder();
        // 不同的租户包名不一样
        String drlContent = drlFileContent.append(ruleConstructor.buildPackageInfo())
                .append(ruleConstructor.buildImport(importSet)).append("\n\n")
                .append(ruleConstructor.buildGlobal()).append("\n\n")
                .append(String.join("\n\n", drls))
                .toString();
        cacheClient.set(tenantId,drlContent);
        return drlContent;

    }

}
