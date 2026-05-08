package com.learnhub.user.userservice.controller;

import com.learnhub.common.result.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @author wzllby
 * @date 2026年04月29日 21:39
 */
@RestController
@RequestMapping("/user")
public class HealthController {
    @Value("${spring.application.name}")
    private String serviceName;

    @Value("${server.port}")
    private String port;

    /**
     * 健康检查接口
     */
    @GetMapping("/health")
    public Result<Map<String, String>> health() {
        Map<String, String> data = new HashMap<>();
        data.put("service", serviceName);
        data.put("port", port);
        data.put("status", "running");
        return Result.success(data);
    }

    /**
     * 测试common模块的Result是否能正常使用
     */
    @GetMapping("/hello")
    public Result<String> hello() {
        return Result.success("Hello from devlearn-user!");
    }
}
