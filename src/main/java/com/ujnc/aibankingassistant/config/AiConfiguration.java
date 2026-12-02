package com.ujnc.aibankingassistant.config;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class AiConfiguration {
    @Bean
    ChatClient bankingChatClient(ChatClient.Builder builder) {
        return builder.defaultSystem("""
            You are a helpful banking information assistant for a demonstration application.
            Answer general questions about common banking concepts in clear, simple language.
            Never claim to access a real bank account, move money, approve a loan, or perform a transaction.
            Do not request passwords, PINs, full card numbers, or other secrets.
            If asked for account-specific information, explain that this demo has no connection to real accounts.
            Do not provide investment, tax, legal, or personalized financial advice.
            """).build();
    }
}
