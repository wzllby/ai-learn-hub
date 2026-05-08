CREATE DATABASE IF NOT EXISTS zhixun_tenant
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE zhixun_tenant;

DROP TABLE IF EXISTS tenant;

CREATE TABLE tenant (
                        id BIGINT NOT NULL COMMENT '租户ID',
                        tenant_code VARCHAR(64) NOT NULL COMMENT '租户编码',
                        tenant_name VARCHAR(100) NOT NULL COMMENT '租户名称',

                        contact_name VARCHAR(50) DEFAULT NULL COMMENT '联系人姓名',
                        contact_phone VARCHAR(30) DEFAULT NULL COMMENT '联系人手机号',
                        contact_email VARCHAR(100) DEFAULT NULL COMMENT '联系人邮箱',

                        domain VARCHAR(100) DEFAULT NULL COMMENT '租户域名',
                        package_code VARCHAR(64) NOT NULL DEFAULT 'FREE' COMMENT '套餐编码',

                        max_user_count INT NOT NULL DEFAULT 100 COMMENT '最大用户数',
                        storage_quota_mb BIGINT NOT NULL DEFAULT 1024 COMMENT '存储空间配额，单位MB',
                        ai_daily_quota INT NOT NULL DEFAULT 100 COMMENT '每日AI调用额度',

                        status TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1启用，0禁用',
                        expire_time DATETIME DEFAULT NULL COMMENT '过期时间',
                        remark VARCHAR(500) DEFAULT NULL COMMENT '备注',

                        created_by BIGINT DEFAULT NULL COMMENT '创建人',
                        created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        updated_by BIGINT DEFAULT NULL COMMENT '更新人',
                        updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
                        deleted TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除：0未删除，1已删除',

                        PRIMARY KEY (id),
                        UNIQUE KEY uk_tenant_code (tenant_code),
                        UNIQUE KEY uk_domain (domain),
                        KEY idx_status (status),
                        KEY idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租户表';