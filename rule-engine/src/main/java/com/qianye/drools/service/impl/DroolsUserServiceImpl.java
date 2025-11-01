package com.qianye.drools.service.impl;

import com.qianye.drools.entity.DroolsUser;
import com.qianye.drools.mapper.DroolsUserMapper;
import com.qianye.drools.service.IDroolsUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@Service
@Primary
public class DroolsUserServiceImpl extends ServiceImpl<DroolsUserMapper, DroolsUser> implements IDroolsUserService {

}
