package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsAttribute;
import com.qianye.drools.mapper.DroolsAttributeMapper;
import com.qianye.drools.service.IDroolsAttributeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 属性表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
@Primary
public class DroolsAttributeServiceImpl extends ServiceImpl<DroolsAttributeMapper, DroolsAttribute> implements IDroolsAttributeService {

}
