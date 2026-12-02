package com.ujnc.aibankingassistant.controller;
import com.ujnc.aibankingassistant.dto.ChatRequest;
import com.ujnc.aibankingassistant.dto.ChatResponse;
import com.ujnc.aibankingassistant.service.BankingAssistantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/chat")
public class ChatController {
    private final BankingAssistantService assistantService;
    public ChatController(BankingAssistantService assistantService) {
        this.assistantService = assistantService;
    }
    @PostMapping
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        return assistantService.answer(request.question());
    }
}
