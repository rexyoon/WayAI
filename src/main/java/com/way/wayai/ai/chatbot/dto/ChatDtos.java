package com.way.wayai.ai.chatbot.dto;

import jakarta.validation.constraints.NotBlank;
public class ChatDtos {

    public record CreateSessionResponse(Long sessionId, String status) {}

    public record SendMessageRequest(
            @NotBlank(message = "message는 필수입니다.")
            String message
    ) {}

    public record SendMessageResponse(
            Long sessionId,
            String aiReply
    ) {}

    public record SessionStateResponse(
            Long sessionId,
            String status,
            String pickupLocation,
            String pickupDateTime,
            String returnDateTime,
            String carType
    ) {}
}