package com.learnhub.tenant.tenantservice.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learnhub.common.result.Result;
import com.learnhub.tenant.tenantservice.domain.request.TenantCreateRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantPageRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantUpdateRequest;
import com.learnhub.tenant.tenantservice.domain.vo.TenantVO;
import com.learnhub.tenant.tenantservice.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * @author wzllby
 * @date 2026年05月08日 22:34
 */
@RestController
@RequestMapping("/api/tenant/tenants")
@RequiredArgsConstructor
public class TenantController {
    private final TenantService tenantService;

    @PostMapping
    public Result<Long> createTenant(@Valid @RequestBody TenantCreateRequest request) {
        Long tenantId = tenantService.createTenant(request);
        return Result.success(tenantId);
    }

    @GetMapping("/{id}")
    public Result<TenantVO> getTenantById(@PathVariable Long id) {
        return Result.success(tenantService.getTenantById(id));
    }

    @GetMapping("/page")
    public Result<Page<TenantVO>> pageTenants(TenantPageRequest request) {
        return Result.success(tenantService.pageTenants(request));
    }

    @PutMapping("/{id}")
    public Result<Void> updateTenant(@PathVariable Long id,
                                     @Valid @RequestBody TenantUpdateRequest request) {
        tenantService.updateTenant(id, request);
        return Result.success();
    }

    @PatchMapping("/{id}/enable")
    public Result<Void> enableTenant(@PathVariable Long id) {
        tenantService.enableTenant(id);
        return Result.success();
    }

    @PatchMapping("/{id}/disable")
    public Result<Void> disableTenant(@PathVariable Long id) {
        tenantService.disableTenant(id);
        return Result.success();
    }
}
