package com.codegnan.service;

import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final GoogleGenAiChatModel model;

    public ChatService(GoogleGenAiChatModel model) {
        this.model = model;
    }

    public String getChatResponse(String prompt) {
        return model.call(prompt);
    }
}
