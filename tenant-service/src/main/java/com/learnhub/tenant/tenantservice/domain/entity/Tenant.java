package com.learnhub.tenant.tenantservice.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author wzllby
 * @date 2026年05月08日 22:35
 */
@Data
@TableName("tenant")
public class Tenant {
    @TableId(type = IdType.ASSIGN_ID)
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

    /**
     * 状态：1启用，0禁用
     */
    private Integer status;

    private LocalDateTime expireTime;

    private String remark;

    private Long createdBy;

    private LocalDateTime createdAt;

    private Long updatedBy;

    private LocalDateTime updatedAt;

    @TableLogic
    private Integer deleted;
}
