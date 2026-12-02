package com.ujnc.aibankingassistant.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ujnc.aibankingassistant.dto.ChatResponse;
import com.ujnc.aibankingassistant.service.BankingAssistantService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(ChatController.class)
class ChatControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;
    @MockitoBean BankingAssistantService assistantService;
    @Test
    void returnsAssistantAnswerForValidQuestion() throws Exception {
        when(assistantService.answer("What is a savings account?"))
            .thenReturn(new ChatResponse("A savings account lets you save money and may earn interest.", "Demo disclaimer"));
        mockMvc.perform(post("/api/chat").contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(java.util.Map.of("question", "What is a savings account?"))))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.answer").value("A savings account lets you save money and may earn interest."))
            .andExpect(jsonPath("$.disclaimer").value("Demo disclaimer"));
    }
    @Test
    void rejectsBlankQuestion() throws Exception {
        mockMvc.perform(post("/api/chat").contentType(MediaType.APPLICATION_JSON)
                .content("{\"question\":\"\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").value("Question must not be blank"));
    }
}
