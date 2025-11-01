create table drools_attribute
(
    id              int auto_increment comment '主键'
        primary key,
    tenant_id       varchar(20)       not null comment '租户id',
    rule_code       varchar(100)      not null comment '规则code',
    attribute_code  varchar(100)      not null comment '属性code',
    attribute_value varchar(20)       not null comment '属性值',
    create_time     datetime          not null comment '创建时间',
    update_time     datetime          not null comment '更新时间',
    status          tinyint default 1 not null comment '数据状态',
    creator         varchar(20)       not null comment '创建者',
    updater         varchar(20)       not null comment '更新者'
)
    comment '属性表';

INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (5, 'idsfas23', 'eyghfdrb', 'salience', '10', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (6, 'idsfas23', 'gsgchrdg', 'salience', '10', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (7, 'idsfas23', 'dngjytdx', 'salience', '10', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (8, 'idsfas23', 'nfhhtrlh', 'salience', '10', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (9, 'w8q3dsd5', '432fsfex', 'salience', '10', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (10, 'idsfas23', 'nfhhtrlh', 'no-loop', 'true', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (11, 'idsfas23', '432fsfex', 'no-loop', 'true', '2024-02-25 12:00:10', '2024-02-25 12:00:10', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (13, 'idsfas23', '432fsfex', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (14, 'idsfas23', 'nfhhtrlh', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (15, 'idsfas23', 'eyghfdrb', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (16, 'idsfas23', 'gsgchrdg', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (17, 'idsfas23', 'dngjytdx', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
INSERT INTO drools.drools_attribute (id, tenant_id, rule_code, attribute_code, attribute_value, create_time, update_time, status, creator, updater) VALUES (18, 'w8q3dsd5', '432fsfex', 'lock-on-active', 'true', '2024-02-28 22:21:47', '2024-02-28 22:21:48', 1, 'admin', 'admin');
