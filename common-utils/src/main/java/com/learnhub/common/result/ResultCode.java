package com.learnhub.common.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author wzllby
 * @date 2026年04月28日 22:32
 */
@Getter
@AllArgsConstructor
public enum  ResultCode {
    SUCCESS(200, "成功"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未授权"),
    FORBIDDEN(403, "禁止访问"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部错误"),

    // 业务状态码 1xxx
    USER_NOT_EXIST(1001, "用户不存在"),
    PASSWORD_ERROR(1002, "密码错误"),
    USER_ALREADY_EXIST(1003, "用户已存在"),
    TENANT_NOT_FOUND(1004, "租户不存在"),
    PARAM_ERROR(1005, "参数错误"),

    // AI相关 2xxx
    AI_SERVICE_ERROR(2001, "AI服务异常"),
    AI_RATE_LIMIT(2002, "AI接口限流"),
    AI_TOKEN_EXCEEDED(2003, "Token超限");

    private final Integer code;
    private final String message;
}
