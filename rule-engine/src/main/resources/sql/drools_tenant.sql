create table drools_tenant
(
    id          int auto_increment comment '主键'
        primary key,
    tenant_id   varchar(20)       not null comment '租户id',
    tenant_name varchar(100)      not null comment '租户名称',
    access_key  varchar(20)       not null comment '公钥',
    secret_key  varchar(20)       null comment '密钥',
    create_time datetime          not null comment '创建时间',
    update_time datetime          not null comment '更新时间',
    status      tinyint default 1 not null comment '数据状态',
    creator     varchar(20)       not null comment '创建者',
    updater     varchar(20)       not null comment '更新者',
    constraint drools_attribute_pk
        unique (tenant_id)
)
    comment '租户表';

INSERT INTO drools.drools_tenant (id, tenant_id, tenant_name, access_key, secret_key, create_time, update_time, status, creator, updater) VALUES (1, 'w8q3dsd5', '风控系统', '1708355294432', null, '2024-02-19 19:38:50', '2024-02-19 19:38:53', 1, 'admin', 'admin');
INSERT INTO drools.drools_tenant (id, tenant_id, tenant_name, access_key, secret_key, create_time, update_time, status, creator, updater) VALUES (2, 'rwe45dsf', '权限系统', '1708322945760', null, '2024-02-19 19:39:38', '2024-02-19 19:39:40', 1, 'admin', 'admin');
INSERT INTO drools.drools_tenant (id, tenant_id, tenant_name, access_key, secret_key, create_time, update_time, status, creator, updater) VALUES (3, 'idsfas23', '告警系统', '1708343145324', null, '2024-02-19 19:40:25', '2024-02-19 19:40:26', 1, 'admin', 'admin');
