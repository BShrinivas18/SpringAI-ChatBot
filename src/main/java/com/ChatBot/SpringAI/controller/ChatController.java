package com.ChatBot.SpringAI.controller;

import com.ChatBot.SpringAI.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public String chat(@RequestBody String message) {
        return chatService.generateResponse(message);
    }
}