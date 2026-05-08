package com.learnhub.common.tenant;

/**
 * @author wzllby
 * @date 2026年05月08日 22:03
 */
public class TenantContext {
    private static final ThreadLocal<Long> TENANT_ID_HOLDER = new ThreadLocal<>();

    public static void setTenantId(Long tenantId) {
        TENANT_ID_HOLDER.set(tenantId);
    }

    public static Long getTenantId() {
        return TENANT_ID_HOLDER.get();
    }

    public static Long getRequiredTenantId() {
        Long tenantId = getTenantId();
        if (tenantId == null) {
            throw new IllegalStateException("租户上下文不存在");
        }
        return tenantId;
    }

    public static void clear() {
        TENANT_ID_HOLDER.remove();
    }
}
