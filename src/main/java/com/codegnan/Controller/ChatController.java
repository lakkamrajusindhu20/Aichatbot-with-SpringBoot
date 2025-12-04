package com.codegnan.Controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.service.ChatService;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/api/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> req) {

        String message = req.get("message");
        System.out.println("USER: " + message);

        String response = chatService.getChatResponse(message);
        System.out.println("AI: " + response);

        return Map.of("response", response);
    }
}