package com.ujnc.aibankingassistant.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record ChatRequest(
    @NotBlank(message = "Question must not be blank")
    @Size(max = 2000, message = "Question must be 2000 characters or fewer")
    String question
) {}
