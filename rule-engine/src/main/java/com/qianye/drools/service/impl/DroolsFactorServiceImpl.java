package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsFactor;
import com.qianye.drools.mapper.DroolsFactorMapper;
import com.qianye.drools.service.IDroolsFactorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 因子表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
@Primary
public class DroolsFactorServiceImpl extends ServiceImpl<DroolsFactorMapper, DroolsFactor> implements IDroolsFactorService {

}
