package com.ujnc.aibankingassistant.service;
import com.ujnc.aibankingassistant.dto.ChatResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
@Service
public class BankingAssistantService {
    private static final String DISCLAIMER =
        "Demo only. This response is general information, not financial advice. No real account data is accessed.";
    private final ChatClient chatClient;
    public BankingAssistantService(ChatClient bankingChatClient) {
        this.chatClient = bankingChatClient;
    }
    public ChatResponse answer(String question) {
        String answer = chatClient.prompt().user(question).call().content();
        if (answer == null || answer.isBlank()) {
            answer = "I couldn't generate a response. Please try asking in a different way.";
        }
        return new ChatResponse(answer, DISCLAIMER);
    }
}
