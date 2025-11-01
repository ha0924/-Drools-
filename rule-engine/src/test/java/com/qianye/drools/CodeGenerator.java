package com.qianye.drools;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DateType;

import java.util.Collections;

/**
 * refer to https://zhuanlan.zhihu.com/p/627068187?utm_id=0
 */
public class CodeGenerator {
    private static String projectUrl="C:\\Users\\qinyuan\\IdeaProjects\\rule-engine";
    private static String packageUrl="com.qianye.drools";
    public static void main(String[] args) {
        FastAutoGenerator.create("jdbc:mysql://xxx:3306/drools", "drools", "123456")
                .globalConfig(builder -> {
                    builder.author("qianye") // 设置作者
                            .enableSwagger() // 开启 swagger 模式
                            .fileOverride() // 覆盖已生成文件
                            .dateType(DateType.ONLY_DATE).disableOpenDir().outputDir(projectUrl+"\\src\\main\\java"); // 指定输出目录
                }).packageConfig(builder -> {
                    builder.parent(packageUrl) // 设置父包名
                            .moduleName(null) // 设置父包模块名
                            .pathInfo(Collections.singletonMap(OutputFile.xml, projectUrl+"\\src\\main\\resources\\mybatis\\mapping")); // 设置mapperXml生成路径
                }).strategyConfig(builder -> {
                    builder.entityBuilder().enableLombok();
                    builder.controllerBuilder().enableHyphenStyle().enableRestStyle();
                    builder.addInclude("drools_rule") // 设置需要生成的表名
//                    builder.addInclude("drools_factor", "drools_attribute", "drools_action", "drools_rule", "drools_user","drools_tenant") // 设置需要生成的表名
                            .addTablePrefix("RULE_"); // 设置过滤表前缀
                })
                .execute();
    }
}
