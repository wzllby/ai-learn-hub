package com.learnhub.tenant.tenantservice.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author wzllby
 * @date 2026年05月08日 22:38
 */
@Data
public class TenantVO {
    private Long id;

    private String tenantCode;

    private String tenantName;

    private String contactName;

    private String contactPhone;

    private String contactEmail;

    private String domain;

    private String packageCode;

    private Integer maxUserCount;

    private Long storageQuotaMb;

    private Integer aiDailyQuota;

    private Integer status;

    private LocalDateTime expireTime;

    private String remark;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
