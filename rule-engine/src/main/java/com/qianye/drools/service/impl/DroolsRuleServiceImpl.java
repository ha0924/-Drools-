package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsRule;
import com.qianye.drools.mapper.DroolsRuleMapper;
import com.qianye.drools.service.IDroolsRuleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 规则表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
@Primary
public class DroolsRuleServiceImpl extends ServiceImpl<DroolsRuleMapper, DroolsRule> implements IDroolsRuleService {

}
