package com.learnhub.common.tenant;

/**
 * @author wzllby
 * @date 2026年05月08日 22:03
 */
public class TenantUtils {
    private TenantUtils() {
    }

    public static String buildRedisKey(String businessKey) {
        Long tenantId = TenantContext.getRequiredTenantId();
        return "tenant:" + tenantId + ":" + businessKey;
    }

    public static String buildRedisKey(Long tenantId, String businessKey) {
        return "tenant:" + tenantId + ":" + businessKey;
    }
}
