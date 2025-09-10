package com.example.aichatbot.controller;

import com.example.aichatbot.service.OpenAiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {
    @Autowired
    private OpenAiService openAiService;

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String userMessage = request.get("message");
        String aiResponse = openAiService.getChatResponse(userMessage);
        return Map.of("response", aiResponse);
    }
}
