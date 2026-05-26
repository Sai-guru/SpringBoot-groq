package com.example.groqchat.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.groqchat.dto.ChatRequest;


@RestController
@RequestMapping("/ai")
public class AiController {

    private final ChatClient chatClient;

    public AiController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @PostMapping("/chat")
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) {

        String response = chatClient
                .prompt()
                .user(request.userInput())
                .call()
                .content();

        return ResponseEntity.ok(response);
    }
}
