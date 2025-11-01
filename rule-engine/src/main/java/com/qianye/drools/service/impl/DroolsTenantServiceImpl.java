package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsTenant;
import com.qianye.drools.mapper.DroolsTenantMapper;
import com.qianye.drools.service.IDroolsTenantService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 租户表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
public class DroolsTenantServiceImpl extends ServiceImpl<DroolsTenantMapper, DroolsTenant> implements IDroolsTenantService {

}
