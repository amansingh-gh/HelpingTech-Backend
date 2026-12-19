package com.helpdesk.help_desk_backend.controller;

import com.helpdesk.help_desk_backend.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import reactor.core.publisher.Flux;

@Controller
@RequestMapping("api/chat/ai-helpdesk")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;

    @PostMapping
    public ResponseEntity<String> getResponse(@RequestParam String query, @RequestParam String sessionId){
        return ResponseEntity.ok(aiService.getResponseFromAssistant(query,sessionId));
    }
    @PostMapping("/stream")
    public Flux<String> systemResponse(@RequestParam String query, @RequestParam String sessionId){
        return aiService.streamResponseFromAssistant(query, sessionId);
    }
}