package com.example.EcommerceRagSupport;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @GetMapping("/query")
    public Map<String, String> query(@RequestParam String question) {
        return Map.of("answer", chatbotService.answerUserQuery(question));
    }

    @PostMapping("/knowledge-base/load")
    public Map<String, Object> loadKnowledgeBase() {
        int chunksLoaded = chatbotService.loadKnowledgeBase();
        return Map.of("status", "loaded", "chunks", chunksLoaded);
    }
}