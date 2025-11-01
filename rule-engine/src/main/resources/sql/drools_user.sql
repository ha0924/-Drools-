create table drools_user
(
    id          int auto_increment comment '主键'
        primary key,
    tenant_id   varchar(20)       not null comment '租户id',
    user_code   varchar(100)      not null comment 'code',
    user_name   varchar(100)      not null comment '名称',
    password    varchar(100)      not null comment '密码',
    email       varchar(20)       null comment '邮件',
    phone       varchar(20)       null comment '电话',
    create_time datetime          not null comment '创建时间',
    update_time datetime          not null comment '更新时间',
    status      tinyint default 1 not null comment '数据状态',
    creator     varchar(20)       not null comment '创建者',
    updater     varchar(20)       not null comment '更新者',
    constraint drools_attribute_pk
        unique (user_code)
)
    comment '用户表';

INSERT INTO drools.drools_user (id, tenant_id, user_code, user_name, password, email, phone, create_time, update_time, status, creator, updater) VALUES (1, 'idsfas23', 'rewsrezf', 'admin', '123456', 'admin@qq.com', '13000000000', '2024-02-19 19:44:21', '2024-02-19 19:44:25', 1, 'system', 'system');
