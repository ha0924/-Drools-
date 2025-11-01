package com.qianye.drools.controller;

import com.qianye.drools.entity.DroolsUser;
import com.qianye.drools.service.IDroolsUserService;
import com.qianye.drools.service.impl.DroolsUserServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author qianye
 * @since 2024-02-03
 */
@RestController
@RequestMapping("/drools-user")
@Slf4j
public class DroolsUserController implements ApplicationRunner {
    @Resource
    private List<IDroolsUserService> userServices;
    @Resource
    private IDroolsUserService userService;

    @GetMapping("list")
    public Object listUser() {
        List<DroolsUser> list = userService.list();
        log.info("list user result:{}", list);
        return list;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println(userServices.size());
    }
}
