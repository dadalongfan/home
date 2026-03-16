package com.academic;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Academic 学术主页后端应用主类
 *
 * @author Academic Team
 * @version 1.0.0
 */
@SpringBootApplication
@MapperScan("com.academic.mapper")
public class AcademicApplication {

    public static void main(String[] args) {
        SpringApplication.run(AcademicApplication.class, args);
        System.out.println("""

                =====================================
                  Academic 学术主页后端启动成功！
                  API访问地址: http://localhost:8801/api
                =====================================
                """);
    }
}
