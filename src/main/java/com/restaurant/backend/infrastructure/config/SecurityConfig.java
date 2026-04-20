package com.restaurant.backend.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @Configuration 告诉 Spring 这是一个配置类，启动时要优先读取。
 */
@Configuration
public class SecurityConfig {

    /**
     * @Bean 注册一个安全过滤链（也就是我们的保安规则）。
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. 关闭 CSRF（跨站请求伪造）防护。在前后端分离项目中，我们主要靠 JWT 令牌防范，所以这里先关掉。
                .csrf(csrf -> csrf.disable())

                // 2. 配置请求的拦截规则
                .authorizeHttpRequests(auth -> auth
                        // 明确指出：访问 "/api/v1/dishes/featured" 这个接口时，permitAll()（允许所有人直接访问）
                        .requestMatchers("/api/v1/dishes/featured").permitAll()

                        // 作为前期开发测试，我们先把所有接口都暂时放行，以免你处处碰壁。
                        // 等我们后面开发到“JWT 电子手环”时，再把这里收紧。
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}