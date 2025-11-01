package com.qianye.drools.util.drool;

import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.exception.DroolsExceptionEnum;
import com.qianye.drools.listener.AgendaCallBackEventListener;
import com.qianye.drools.exception.UtilsException;
import com.qianye.drools.parser.BaseParser;
import com.qianye.drools.parser.ParseTypeEnum;
import com.qianye.drools.parser.expression.CollectionExpressionEnum;
import com.qianye.drools.parser.expression.IntegerExpressionEnum;
import com.qianye.drools.parser.expression.StringExpressionEnum;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.drools.core.event.DebugRuleRuntimeEventListener;
import org.kie.api.KieBase;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.ReflectionUtils;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 描述：
 * CLASSPATH: com.sky.bluesky.util.DroolsUtil
 * VERSION:   1.0
 */
@Slf4j
public class DroolsUtil {

    private Logger logger = LoggerFactory.getLogger(DroolsUtil.class);

    //KnowledgeBase 缓存(key：场景标识)
    private static Map<String, KieBase> ruleMap = new ConcurrentHashMap<>();

    private DroolsUtil() {
    }

    private static class SingletonHolder {
        static DroolsUtil instance = new DroolsUtil();
    }

    public static DroolsUtil getInstance() {
        return SingletonHolder.instance;
    }

    public static void  populateParseAttribute(BaseParser baseParser,String name,String value,String express){
        Field fieldName = ReflectionUtils.findField(baseParser.getClass(), "attributeName");
        ReflectionUtils.makeAccessible(fieldName);
        ReflectionUtils.setField(fieldName, baseParser, name);

        Field fieldValue = ReflectionUtils.findField(baseParser.getClass(), "attributeValue");
        ReflectionUtils.makeAccessible(fieldValue);
        ReflectionUtils.setField(fieldValue, baseParser, getRealValue(baseParser.support(), value));

        if (StringUtils.isNotEmpty(express)){
            Field fieldExpression = ReflectionUtils.findField(baseParser.getClass(), "expression");
            ReflectionUtils.makeAccessible(fieldExpression);
            ReflectionUtils.setField(fieldExpression, baseParser, getRealExpressEnum(baseParser.support(), express));
        }


    }
    private static Object getRealValue(ParseTypeEnum parseTypeEnum, String value) {
        if (parseTypeEnum == ParseTypeEnum.COLLECTION) {
            String[] split = StringUtils.split(value, ",");
            HashSet<String> set = new HashSet<>(Arrays.asList(split));
            return set;
        }
        if (parseTypeEnum == ParseTypeEnum.INTEGER) {
            return new BigDecimal(value);
        }
        return value;

    }
    private static Object getRealExpressEnum(ParseTypeEnum parseTypeEnum, String value) {
        if (parseTypeEnum == ParseTypeEnum.COLLECTION) {
            return CollectionExpressionEnum.getExpression(value);
        }
        if (parseTypeEnum == ParseTypeEnum.INTEGER) {
            return IntegerExpressionEnum.getExpression(value);
        }
        if (parseTypeEnum == ParseTypeEnum.STRING) {
            return StringExpressionEnum.getExpression(value);
        }
        return value;

    }

    /**
     * 编译规则
     * @param drls
     */
    public void compileDrlRule(List<String> drls){
        for (String drlContent:drls) {
            KieServices kieServices = KieServices.Factory.get();
            KieFileSystem kfs = kieServices.newKieFileSystem();
            String ruleFileName = TheadLocalContext.getTenant() + UUID.randomUUID() + ".drl";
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
        }
    }
    /**
     * <p>
     * 方法说明:根据规则字符串重新编译规则，并将编译后的KieBase存入缓存
     *
     * @param rule  规则字符串
     * @param scene 场景标识
     */
    public KieSession getDrlSession(final String rule, final String scene) {

        try {
            // 设置时间格式
            System.setProperty("drools.dateformat", "yyyy-MM-dd");
            //为防止规则文件名字重复，此处加上时间戳( 格式：场景标识+时间戳+.drl)
            String ruleFileName = scene + System.currentTimeMillis() + ".drl";

            KieServices kieServices = KieServices.Factory.get();
            KieFileSystem kfs = kieServices.newKieFileSystem();
            kfs.write("src/main/resources/com/drools/rules/" + ruleFileName, rule.getBytes("UTF-8"));
            KieBuilder kieBuilder = kieServices.newKieBuilder(kfs).buildAll();
            if (!kieBuilder.getResults().getMessages(Message.Level.ERROR).isEmpty()) {
                logger.error("规则引擎编译错误:{}", kieBuilder.getResults().getMessages());
                throw new UtilsException(DroolsExceptionEnum.DROOLS_INIT_RULE_FAIL_ERROR);
            }
            KieContainer kieContainer = kieServices.newKieContainer(kieServices.getRepository().getDefaultReleaseId());
            KieBase kBase = kieContainer.getKieBase();
            //放入缓存
            ruleMap.put(scene, kBase);
            KieSession kieSession = kBase.newKieSession();
            kieSession.addEventListener(new DebugRuleRuntimeEventListener());
            kieSession.addEventListener(new AgendaCallBackEventListener());
            return kieSession;
        } catch (Exception e) {
            logger.error("规则引擎初始化失败，请查看错误信息:{}", e.getMessage());
            throw new UtilsException(DroolsExceptionEnum.DROOLS_INIT_RULE_FAIL_ERROR);
        }

    }

}
