create table drools_action
(
    id                 int auto_increment comment '主键'
        primary key,
    tenant_id          varchar(20)       not null comment '租户id',
    rule_code          varchar(100)      not null comment '规则code',
    action_result      varchar(50)       not null comment '动作结果',
    action_description varchar(500)      null comment '动作描述',
    ext_info           text              null comment '扩展信息',
    create_time        datetime          not null comment '创建时间',
    update_time        datetime          not null comment '更新时间',
    status             tinyint default 1 not null comment '数据状态',
    creator            varchar(20)       not null comment '创建者',
    updater            varchar(20)       not null comment '更新者'
)
    comment '动作表';

INSERT INTO drools.drools_action (id, tenant_id, rule_code, action_result, action_description, ext_info, create_time, update_time, status, creator, updater) VALUES (1, 'idsfas23', 'nfhhtrlh', 'alarming', '触发报警', '{\\"alarmingType\\":\\"email\\"}', '2024-02-25 11:38:35', '2024-02-25 11:38:36', 1, 'admin', 'admin');
INSERT INTO drools.drools_action (id, tenant_id, rule_code, action_result, action_description, ext_info, create_time, update_time, status, creator, updater) VALUES (2, 'idsfas23', 'eyghfdrb', 'alarming', '触发报警', '{\\"alarmingType\\":\\"dingding\\"}', '2024-02-25 22:57:13', '2024-02-25 22:57:14', 1, 'admin', 'admin');
INSERT INTO drools.drools_action (id, tenant_id, rule_code, action_result, action_description, ext_info, create_time, update_time, status, creator, updater) VALUES (3, 'idsfas23', 'gsgchrdg', 'alarming', '内存触发报警', '{\\"alarmingType\\":\\"dingding\\"}', '2024-02-25 23:00:34', '2024-02-25 23:00:38', 1, 'admin', 'admin');
INSERT INTO drools.drools_action (id, tenant_id, rule_code, action_result, action_description, ext_info, create_time, update_time, status, creator, updater) VALUES (4, 'idsfas23', 'dngjytdx', 'alarming', '磁盘触发报警', '{\\"alarmingType\\":\\"sms\\"}', '2024-02-25 23:02:00', '2024-02-25 23:01:20', 1, 'admin', 'admin');
INSERT INTO drools.drools_action (id, tenant_id, rule_code, action_result, action_description, ext_info, create_time, update_time, status, creator, updater) VALUES (5, 'w8q3dsd5', '432fsfex', 'allowe', '允许访问', null, '2024-03-20 22:42:11', '2024-03-20 22:42:14', 1, 'admin', 'admin');
