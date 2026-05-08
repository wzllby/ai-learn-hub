package com.learnhub.common.constant;

/**
 * @author wzllby
 * @date 2026年04月28日 22:33
 */
public class CommonConstant {
    /** JWT请求头 */
    public static final String AUTH_HEADER = "Authorization";

    /** JWT前缀 */
    public static final String TOKEN_PREFIX = "Bearer ";

    /** 用户ID Header（网关传递给下游服务） */
    public static final String USER_ID_HEADER = "X-User-Id";
}
