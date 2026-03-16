package com.academic;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码生成工具
 * 用于生成正确的 BCrypt 密码哈希
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // 生成 admin123 的 BCrypt 哈希
        String password = "admin123";
        String hash = encoder.encode(password);

        System.out.println("========================================");
        System.out.println("密码: " + password);
        System.out.println("BCrypt 哈希: " + hash);
        System.out.println("哈希长度: " + hash.length());
        System.out.println("========================================");

        // 验证生成的哈希
        boolean matches = encoder.matches(password, hash);
        System.out.println("验证结果: " + (matches ? "✓ 成功" : "✗ 失败"));
        System.out.println("========================================");
    }
}
