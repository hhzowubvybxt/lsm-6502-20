package com.longmao.controller;

import com.longmao.dto.ApiResponse;
import com.longmao.service.ChatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/send")
    public ApiResponse<String> sendMessage(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        if (message == null || message.trim().isEmpty()) {
            return ApiResponse.error(400, "消息不能为空");
        }

        try {
            String response = chatService.generate(message);
            return ApiResponse.success("获取成功", response);
        } catch (Exception e) {
            log.error("Chat generation failed", e);
            return ApiResponse.error(500, "AI生成失败: " + e.getMessage());
        }
    }
}
