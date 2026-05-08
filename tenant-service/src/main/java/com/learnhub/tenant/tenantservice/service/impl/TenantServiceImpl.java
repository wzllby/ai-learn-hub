package com.learnhub.tenant.tenantservice.service.impl;

import com.alibaba.nacos.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.learnhub.common.exception.ComException;
import com.learnhub.common.result.ResultCode;
import com.learnhub.tenant.tenantservice.domain.entity.Tenant;
import com.learnhub.tenant.tenantservice.domain.request.TenantCreateRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantPageRequest;
import com.learnhub.tenant.tenantservice.domain.request.TenantUpdateRequest;
import com.learnhub.tenant.tenantservice.domain.vo.TenantVO;
import com.learnhub.tenant.tenantservice.mapper.TenantMapper;
import com.learnhub.tenant.tenantservice.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @author wzllby
 * @date 2026年05月08日 22:40
 */
@Service
@RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {
    private final TenantMapper tenantMapper;

    @Override
    public Long createTenant(TenantCreateRequest request) {
        checkTenantCodeDuplicate(request.getTenantCode(), null);
        checkDomainDuplicate(request.getDomain(), null);

        Tenant tenant = new Tenant();
        tenant.setTenantCode(request.getTenantCode());
        tenant.setTenantName(request.getTenantName());
        tenant.setContactName(request.getContactName());
        tenant.setContactPhone(request.getContactPhone());
        tenant.setContactEmail(request.getContactEmail());
        tenant.setDomain(request.getDomain());

        tenant.setPackageCode(defaultIfBlank(request.getPackageCode(), "FREE"));
        tenant.setMaxUserCount(defaultIfNull(request.getMaxUserCount(), 100));
        tenant.setStorageQuotaMb(defaultIfNull(request.getStorageQuotaMb(), 1024L));
        tenant.setAiDailyQuota(defaultIfNull(request.getAiDailyQuota(), 100));

        tenant.setStatus(1);
        tenant.setExpireTime(request.getExpireTime());
        tenant.setRemark(request.getRemark());

        tenant.setCreatedAt(LocalDateTime.now());
        tenant.setUpdatedAt(LocalDateTime.now());
        tenant.setDeleted(0);

        tenantMapper.insert(tenant);
        return tenant.getId();
    }

    @Override
    public TenantVO getTenantById(Long id) {
        Tenant tenant = tenantMapper.selectById(id);
        if (tenant == null) {
            throw new ComException(ResultCode.TENANT_NOT_FOUND, "租户不存在");
        }
        return convertToVO(tenant);
    }

    @Override
    public Page<TenantVO> pageTenants(TenantPageRequest request) {
        Page<Tenant> page = new Page<>(request.getCurrent(), request.getSize());

        LambdaQueryWrapper<Tenant> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(StringUtils.hasText(request.getTenantCode()),
                Tenant::getTenantCode,
                request.getTenantCode());

        wrapper.like(StringUtils.hasText(request.getTenantName()),
                Tenant::getTenantName,
                request.getTenantName());

        wrapper.eq(request.getStatus() != null,
                Tenant::getStatus,
                request.getStatus());

        wrapper.orderByDesc(Tenant::getCreatedAt);

        Page<Tenant> tenantPage = tenantMapper.selectPage(page, wrapper);

        Page<TenantVO> voPage = new Page<>();
        voPage.setCurrent(tenantPage.getCurrent());
        voPage.setSize(tenantPage.getSize());
        voPage.setTotal(tenantPage.getTotal());
        voPage.setPages(tenantPage.getPages());

        voPage.setRecords(
                tenantPage.getRecords()
                        .stream()
                        .map(this::convertToVO)
                        .toList()
        );

        return voPage;
    }

    @Override
    public void updateTenant(Long id, TenantUpdateRequest request) {
        Tenant tenant = tenantMapper.selectById(id);
        if (tenant == null) {
            throw new ComException(ResultCode.TENANT_NOT_FOUND);
        }

        checkDomainDuplicate(request.getDomain(), id);

        tenant.setTenantName(request.getTenantName());
        tenant.setContactName(request.getContactName());
        tenant.setContactPhone(request.getContactPhone());
        tenant.setContactEmail(request.getContactEmail());
        tenant.setDomain(request.getDomain());

        tenant.setPackageCode(defaultIfBlank(request.getPackageCode(), tenant.getPackageCode()));
        tenant.setMaxUserCount(defaultIfNull(request.getMaxUserCount(), tenant.getMaxUserCount()));
        tenant.setStorageQuotaMb(defaultIfNull(request.getStorageQuotaMb(), tenant.getStorageQuotaMb()));
        tenant.setAiDailyQuota(defaultIfNull(request.getAiDailyQuota(), tenant.getAiDailyQuota()));

        tenant.setExpireTime(request.getExpireTime());
        tenant.setRemark(request.getRemark());
        tenant.setUpdatedAt(LocalDateTime.now());

        tenantMapper.updateById(tenant);
    }

    @Override
    public void enableTenant(Long id) {
        updateStatus(id, 1);
    }

    @Override
    public void disableTenant(Long id) {
        updateStatus(id, 0);
    }

    private void updateStatus(Long id, Integer status) {
        Tenant tenant = tenantMapper.selectById(id);
        if (tenant == null) {
            throw new ComException(ResultCode.TENANT_NOT_FOUND);
        }

        tenant.setStatus(status);
        tenant.setUpdatedAt(LocalDateTime.now());

        tenantMapper.updateById(tenant);
    }

    private void checkTenantCodeDuplicate(String tenantCode, Long excludeId) {
        LambdaQueryWrapper<Tenant> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Tenant::getTenantCode, tenantCode);

        if (excludeId != null) {
            wrapper.ne(Tenant::getId, excludeId);
        }

        Long count = tenantMapper.selectCount(wrapper);
        if (count != null && count > 0) {
            throw new ComException(ResultCode.PARAM_ERROR, "租户编码已存在");
        }
    }

    private void checkDomainDuplicate(String domain, Long excludeId) {
        if (!StringUtils.hasText(domain)) {
            return;
        }

        LambdaQueryWrapper<Tenant> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Tenant::getDomain, domain);

        if (excludeId != null) {
            wrapper.ne(Tenant::getId, excludeId);
        }

        Long count = tenantMapper.selectCount(wrapper);
        if (count != null && count > 0) {
            throw new ComException(ResultCode.PARAM_ERROR, "租户域名已存在");
        }
    }

    private TenantVO convertToVO(Tenant tenant) {
        TenantVO vo = new TenantVO();

        vo.setId(tenant.getId());
        vo.setTenantCode(tenant.getTenantCode());
        vo.setTenantName(tenant.getTenantName());
        vo.setContactName(tenant.getContactName());
        vo.setContactPhone(tenant.getContactPhone());
        vo.setContactEmail(tenant.getContactEmail());
        vo.setDomain(tenant.getDomain());
        vo.setPackageCode(tenant.getPackageCode());
        vo.setMaxUserCount(tenant.getMaxUserCount());
        vo.setStorageQuotaMb(tenant.getStorageQuotaMb());
        vo.setAiDailyQuota(tenant.getAiDailyQuota());
        vo.setStatus(tenant.getStatus());
        vo.setExpireTime(tenant.getExpireTime());
        vo.setRemark(tenant.getRemark());
        vo.setCreatedAt(tenant.getCreatedAt());
        vo.setUpdatedAt(tenant.getUpdatedAt());

        return vo;
    }

    private String defaultIfBlank(String value, String defaultValue) {
        return StringUtils.hasText(value) ? value : defaultValue;
    }

    private <T> T defaultIfNull(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }
}
