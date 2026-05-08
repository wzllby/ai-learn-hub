package com.learnhub.tenant.tenantservice.domain.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author wzllby
 * @date 2026年05月08日 22:38
 */
@Data
public class TenantUpdateRequest {
    @NotBlank(message = "租户名称不能为空")
    private String tenantName;

    private String contactName;

    private String contactPhone;

    @Email(message = "联系人邮箱格式不正确")
    private String contactEmail;

    private String domain;

    private String packageCode;

    @Min(value = 1, message = "最大用户数必须大于0")
    private Integer maxUserCount;

    @Min(value = 1, message = "存储空间配额必须大于0")
    private Long storageQuotaMb;

    @Min(value = 1, message = "每日AI调用额度必须大于0")
    private Integer aiDailyQuota;

    private LocalDateTime expireTime;

    private String remark;
}
