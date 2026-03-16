package com.academic.service;

import com.academic.common.JwtUtil;
import com.academic.dto.LoginRequest;
import com.academic.dto.LoginResponse;
import com.academic.entity.Admin;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 认证服务层
 *
 * @author Academic Team
 */
@Slf4j
@Service
public class AuthService {

    @Autowired
    private AdminService adminService;

    @Autowired
    private JwtUtil jwtUtil;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;

    /**
     * 管理员登录
     *
     * @param request 登录请求
     * @return 登录响应
     */
    public LoginResponse login(LoginRequest request) {
        // 查找管理员
        Admin admin = adminService.findByUsername(request.getUsername());

        if (admin == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 验证密码
        if (!adminService.matchesPassword(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 生成JWT Token
        String token = jwtUtil.generateToken(admin.getUsername());

        log.info("管理员登录成功: {}", admin.getUsername());

        return LoginResponse.builder()
                .token(token)
                .username(admin.getUsername())
                .tokenType("Bearer")
                .expiresIn(jwtExpiration)
                .build();
    }

    /**
     * 验证Token
     *
     * @param token JWT Token
     * @return 是否有效
     */
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }

    /**
     * 从Token中获取用户名
     *
     * @param token JWT Token
     * @return 用户名
     */
    public String getUsernameFromToken(String token) {
        return jwtUtil.getUsernameFromToken(token);
    }
}
