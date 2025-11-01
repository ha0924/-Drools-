create table drools_factor
(
    id           int auto_increment comment '主键'
        primary key,
    tenant_id    varchar(20)       not null comment '租户id',
    factor_code  varchar(100)      not null comment '因子code',
    rule_code    varchar(100)      not null comment '规则code',
    factor_name  varchar(100)      null comment '因子名称',
    factor_value varchar(100)      not null comment '因子值',
    express      varchar(50)       not null comment '表达式',
    type         varchar(50)       not null comment '因子类型',
    create_time  datetime          not null comment '创建时间',
    update_time  datetime          not null comment '更新时间',
    status       tinyint default 1 not null comment '数据状态',
    creator      varchar(20)       not null comment '创建者',
    updater      varchar(20)       not null comment '更新者',
    constraint drools_attribute_pk
        unique (factor_code)
)
    comment '因子表';

INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (1, 'idsfas23', 'twtregdn', 'eyghfdrb', 'cpu', '70', '>', 'INTEGER', '2024-02-19 22:07:12', '2024-02-19 22:07:22', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (2, 'idsfas23', 'kgjvjtjf', 'gsgchrdg', '内存', '70', '>', 'INTEGER', '2024-02-19 22:07:14', '2024-02-19 22:07:24', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (3, 'idsfas23', 'gdgfehdf', 'dngjytdx', '磁盘', '80', '>', 'INTEGER', '2024-02-19 22:07:15', '2024-02-19 22:07:25', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (4, 'idsfas23', 'bcbdfejy', 'nfhhtrlh', 'qps上限', '50', '>', 'INTEGER', '2024-02-19 22:07:17', '2024-02-19 22:07:27', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (5, 'idsfas23', 'lvsrgrw', 'nfhhtrlh', 'qps 下限', '5', '<', 'INTEGER', '2024-02-19 22:07:18', '2024-02-19 22:07:28', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (6, 'w8q3dsd5', 'dsfexgdd', '432fsfex', '版本', '100', '>=', 'INTEGER', '2024-02-19 22:07:19', '2024-02-19 22:07:29', 1, 'admin', 'admin');
INSERT INTO drools.drools_factor (id, tenant_id, factor_code, rule_code, factor_name, factor_value, express, type, create_time, update_time, status, creator, updater) VALUES (7, 'w8q3dsd5', 'idensed', '432fsfex', '浏览器类型', 'chrome', '==', 'STRING', '2024-02-19 22:07:20', '2024-02-19 22:07:31', 1, 'admin', 'admin');
