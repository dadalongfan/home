package com.academic.controller;

import com.academic.common.Result;
import com.academic.dto.LoginRequest;
import com.academic.dto.LoginResponse;
import com.academic.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 *
 * @author Academic Team
 */
@Slf4j
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * 管理员登录
     *
     * @param request 登录请求
     * @return 登录响应（包含JWT Token）
     */
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            LoginResponse response = authService.login(request);
            return Result.success("登录成功", response);
        } catch (Exception e) {
            log.error("登录失败: {}", e.getMessage());
            return Result.error(e.getMessage());
        }
    }

    /**
     * 验证Token
     *
     * @param token JWT Token
     * @return 是否有效
     */
    @GetMapping("/validate")
    public Result<Boolean> validateToken(@RequestHeader("Authorization") String token) {
        try {
            // 移除 "Bearer " 前缀
            String jwtToken = token.replace("Bearer ", "");
            boolean isValid = authService.validateToken(jwtToken);
            return Result.success(isValid);
        } catch (Exception e) {
            return Result.success(false);
        }
    }

    /**
     * 获取当前用户信息
     *
     * @param token JWT Token
     * @return 用户名
     */
    @GetMapping("/current-user")
    public Result<String> getCurrentUser(@RequestHeader("Authorization") String token) {
        try {
            // 移除 "Bearer " 前缀
            String jwtToken = token.replace("Bearer ", "");
            String username = authService.getUsernameFromToken(jwtToken);
            return Result.success(username);
        } catch (Exception e) {
            return Result.error("Token无效");
        }
    }
}
