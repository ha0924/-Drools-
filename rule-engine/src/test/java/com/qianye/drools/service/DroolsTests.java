package com.qianye.drools.service;

import com.alibaba.fastjson.JSON;
import com.qianye.drools.ApplicationTests;
import com.qianye.drools.config.thread.TheadLocalContext;
import com.qianye.drools.model.EvaluateResult;
import com.qianye.drools.model.RuleFactObject;
import com.qianye.drools.parser.BaseParser;
import com.qianye.drools.parser.FactorParserFactory;
import com.qianye.drools.parser.ParseTypeEnum;
import com.qianye.drools.request.ExecuteRuleRequest;
import com.qianye.drools.request.FactorRequest;
import com.qianye.drools.util.drool.DroolsUtil;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Slf4j
//单元测试中默认事务会回滚,使用注解 @Rollback(false)取消回滚
@Transactional
@RunWith(JUnit4ClassRunner.class)
public class DroolsTests extends ApplicationTests {

    @Resource
    private DroolsRuleEngineService droolsRuleEngineService;

    /**
     * <p>
     * 方法说明:  测试规则
     */
    @Test
    public void executeDroolsTest() {
        // 匹配上规则 qps预警阈值
        String request = "{\n" +
                "          \"tenantId\":  \"idsfas23\",\n" +
                "          \"factorRequests\":  [\n" +
                "                    {\n" +
                "                              \"attributeName\":  \"内存\",\n" +
                "                              \"attributeType\":  \"INTEGER\",\n" +
                "                              \"attributeValue\":  80\n" +
                "                    },\n" +
                "                    {\n" +
                "                              \"attributeName\":  \"qps 下限\",\n" +
                "                              \"attributeType\":  \"INTEGER\",\n" +
                "                              \"attributeValue\":  3\n" +
                "                    }\n" +
                "          ]\n" +
                "}";
        ExecuteRuleRequest executeRuleRequest = JSON.parseObject(request, ExecuteRuleRequest.class);
        try {
            TheadLocalContext.setTenant(executeRuleRequest.getTenantId());
            List<FactorRequest> factorRequests = executeRuleRequest.getFactorRequests();
            List<BaseParser> parserList = convert2FactorParse(factorRequests);

            RuleFactObject object = new RuleFactObject();
            object.getFactObjectList().addAll(parserList);
            EvaluateResult response = this.droolsRuleEngineService.execute(object);
            log.info("execute success, response is:{}", JSON.toJSONString(response));
        } catch (Exception e) {
            log.error("Drool异常:", e);
        }
    }

    private List<BaseParser> convert2FactorParse(List<FactorRequest> factorRequests) {
        List<BaseParser> parserList = new ArrayList<>(factorRequests.size());
        for (FactorRequest request : factorRequests) {
            BaseParser baseParser = FactorParserFactory.findParserByFactoryType(ParseTypeEnum.valueOf(request.getAttributeType()));

            DroolsUtil.populateParseAttribute(baseParser, request.getAttributeName(), request.getAttributeValue(), null);

            parserList.add(baseParser);
        }
        return parserList;
    }

}
