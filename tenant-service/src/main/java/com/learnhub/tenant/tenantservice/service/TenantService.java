package com.learnhub.tenant.tenantservice.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learnhub.tenant.tenantservice.domain.request.TenantCreateRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantPageRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantUpdateRequest;
import com.learnhub.tenant.tenantservice.domain.vo.TenantVO;

/**
 * @author wzllby
 * @date 2026年05月08日 22:40
 */
public interface TenantService {
    Long createTenant(TenantCreateRequest request);

    TenantVO getTenantById(Long id);

    Page<TenantVO> pageTenants(TenantPageRequest request);

    void updateTenant(Long id, TenantUpdateRequest request);

    void enableTenant(Long id);

    void disableTenant(Long id);
}
