create table drools_rule
(
    id               int auto_increment comment '主键'
        primary key,
    tenant_id        varchar(20)       not null comment '租户id',
    rule_code        varchar(100)      not null comment '规则code',
    rule_name        varchar(100)      not null comment '规则名称',
    rule_description varchar(500)      null comment '规则描述',
    rule_condition   varchar(500)      null comment '规则条件，由因子和逻辑式组成',
    callback_url     varchar(500)      null comment '回调地址',
    callback_switch  tinyint default 0 null comment '回调开关',
    create_time      datetime          not null comment '创建时间',
    update_time      datetime          not null comment '更新时间',
    status           tinyint default 1 not null comment '数据状态',
    creator          varchar(20)       not null comment '创建者',
    updater          varchar(20)       not null comment '更新者',
    ext_info         text              null comment '扩展字段',
    constraint drools_attribute_pk
        unique (rule_code)
)
    comment '规则表';

INSERT INTO drools.drools_rule (id, tenant_id, rule_code, rule_name, rule_description, rule_condition, callback_url, callback_switch, create_time, update_time, status, creator, updater, ext_info) VALUES (1, 'w8q3dsd5', '432fsfex', '浏览器限制', '浏览器为chrome,版本大于100', 'dsfexgdd&&idensed', '', 0, '2024-02-19 19:47:35', '2024-02-19 19:47:34', 1, 'admin', 'admin', null);
INSERT INTO drools.drools_rule (id, tenant_id, rule_code, rule_name, rule_description, rule_condition, callback_url, callback_switch, create_time, update_time, status, creator, updater, ext_info) VALUES (2, 'idsfas23', 'eyghfdrb', 'cpu预警阈值', 'cpu利用率大于70%', 'twtregdn', null, 0, '2024-02-19 19:58:50', '2024-02-19 19:58:56', 1, 'admin', 'admin', null);
INSERT INTO drools.drools_rule (id, tenant_id, rule_code, rule_name, rule_description, rule_condition, callback_url, callback_switch, create_time, update_time, status, creator, updater, ext_info) VALUES (3, 'idsfas23', 'gsgchrdg', '内存预警阈值', '内存利用率大于70%', 'kgjvjtjf', 'https://www.baidu.com', 1, '2024-02-19 19:58:52', '2024-02-19 19:58:57', 1, 'admin', 'admin', null);
INSERT INTO drools.drools_rule (id, tenant_id, rule_code, rule_name, rule_description, rule_condition, callback_url, callback_switch, create_time, update_time, status, creator, updater, ext_info) VALUES (4, 'idsfas23', 'dngjytdx', '磁盘预警阈值', '磁盘利用率大于80%', 'gdgfehdf', null, 0, '2024-02-19 19:58:53', '2024-02-19 19:58:58', 1, 'admin', 'admin', null);
INSERT INTO drools.drools_rule (id, tenant_id, rule_code, rule_name, rule_description, rule_condition, callback_url, callback_switch, create_time, update_time, status, creator, updater, ext_info) VALUES (5, 'idsfas23', 'nfhhtrlh', 'qps预警阈值', 'qps环比告警阈值', 'bcbdfejy||lvsrgrw', 'https://www.baidu.com', 1, '2024-02-19 19:58:54', '2024-02-19 19:59:00', 1, 'admin', 'admin', null);
