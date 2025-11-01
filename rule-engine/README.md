# RuleEngine

#### 介绍
基于drools 开发的动态规则引擎，可以从数据库实时加载，适用于复杂的决策场景业务

#### 软件架构
软件架构说明


#### 安装教程
1. 安装jdk, 安装maven,mysql
2. 在resource/sql目录下导入表结构信息, 包含建表设计和初始化数据
3. idea 导入该文件并编译，注意项目jdk 使用1.8
4. 修改application-mysql.properties 中mysql 配置信息
5. 执行com/qianye/drools/service/DroolsTests.java

#### 使用说明

1.  drools-examples 是原生基础drools能力的示例代码，源地址：https://github.com/ityouknow/drools-examples
2. src 目录下是基于drools 的二次开发，实现了规则的自定义，动态加载，复杂规则自由组合等能力
2. 本项目强依赖mysql 需要自己安装

#### 参与贡献

1.  Fork 本仓库
2.  新建 Feat_xxx 分支
3.  提交代码
4.  新建 Pull Request


#### 特技

1.  使用 Readme\_XXX.md 来支持不同的语言，例如 Readme\_en.md, Readme\_zh.md
2.  Gitee 官方博客 [blog.gitee.com](https://blog.gitee.com)
3.  你可以 [https://gitee.com/explore](https://gitee.com/explore) 这个地址来了解 Gitee 上的优秀开源项目
4.  [GVP](https://gitee.com/gvp) 全称是 Gitee 最有价值开源项目，是综合评定出的优秀开源项目
5.  Gitee 官方提供的使用手册 [https://gitee.com/help](https://gitee.com/help)
6.  Gitee 封面人物是一档用来展示 Gitee 会员风采的栏目 [https://gitee.com/gitee-stars/](https://gitee.com/gitee-stars/)
