package com.longmao.controller;

import com.longmao.dto.ApiResponse;
import com.longmao.dto.LoginRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        try {
            Subject subject = SecurityUtils.getSubject();
            UsernamePasswordToken token = new UsernamePasswordToken(
                request.getUsername(), 
                request.getPassword()
            );
            
            subject.login(token);
            
            log.info("User logged in successfully: {}", request.getUsername());
            
            Map<String, Object> result = new HashMap<>();
            result.put("username", request.getUsername());
            
            return ApiResponse.success("登录成功", result);
        } catch (AuthenticationException e) {
            log.warn("Login failed for user: {}", request.getUsername());
            return ApiResponse.error(401, "用户名或密码错误");
        }
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        Subject subject = SecurityUtils.getSubject();
        String username = (String) subject.getPrincipal();
        subject.logout();
        
        log.info("User logged out: {}", username);
        
        return ApiResponse.success("登出成功", null);
    }

    @GetMapping("/current")
    public ApiResponse<Map<String, Object>> getCurrentUser() {
        Subject subject = SecurityUtils.getSubject();
        
        if (subject.isAuthenticated()) {
            Map<String, Object> result = new HashMap<>();
            result.put("username", subject.getPrincipal());
            return ApiResponse.success(result);
        } else {
            return ApiResponse.error(401, "未登录");
        }
    }
}
