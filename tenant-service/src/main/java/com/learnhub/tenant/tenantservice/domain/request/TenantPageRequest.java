package com.learnhub.tenant.tenantservice.domain.request;

import lombok.Data;

/**
 * @author wzllby
 * @date 2026年05月08日 22:38
 */
@Data
public class TenantPageRequest {
    private Long current = 1L;

    private Long size = 10L;

    private String tenantCode;

    private String tenantName;

    /**
     * 状态：1启用，0禁用
     */
    private Integer status;
}
