package com.way.wayai.ai.chatbot;

import com.way.wayai.ai.chatbot.dto.ChatDtos;
import com.way.wayai.global.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/ai/chat")
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/sessions")
    public ApiResponse<ChatDtos.CreateSessionResponse> createSession() {
        return ApiResponse.ok(chatService.createSession());
    }

    @PostMapping("/sessions/{sessionId}/messages")
    public ApiResponse<ChatDtos.SendMessageResponse> sendMessage(
            @PathVariable Long sessionId,
            @Valid @RequestBody ChatDtos.SendMessageRequest req
    ) {
        return ApiResponse.ok(chatService.sendMessage(sessionId, req));
    }

    @GetMapping("/sessions/{sessionId}")
    public ApiResponse<ChatDtos.SessionStateResponse> getState(@PathVariable Long sessionId) {
        return ApiResponse.ok(chatService.getState(sessionId));
    }
}
