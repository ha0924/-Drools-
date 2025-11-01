package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsAction;
import com.qianye.drools.mapper.DroolsActionMapper;
import com.qianye.drools.service.IDroolsActionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 动作表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
@Primary
public class DroolsActionServiceImpl extends ServiceImpl<DroolsActionMapper, DroolsAction> implements IDroolsActionService {

}
