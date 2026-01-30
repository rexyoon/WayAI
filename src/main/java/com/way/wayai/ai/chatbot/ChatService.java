package com.way.wayai.ai.chatbot;

import com.way.wayai.ai.chatbot.dto.ChatDtos;
import com.way.wayai.global.error.BusinessException;
import com.way.wayai.global.error.ErrorCode;
import com.way.wayai.global.infra.ai.AiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatSessionRepository sessionRepository;
    private final ChatMessageRepository messageRepository;
    private final AiClient aiClient;

    @Transactional
    public ChatDtos.CreateSessionResponse createSession() {
        ChatSession session = new ChatSession("ACTIVE");
        ChatSession saved = sessionRepository.save(session);
        return new ChatDtos.CreateSessionResponse(saved.getId(), saved.getStatus());
    }

    @Transactional
    public ChatDtos.SendMessageResponse sendMessage(Long sessionId, ChatDtos.SendMessageRequest req) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "세션을 찾을 수 없습니다."));

        // USER 메시지 저장
        messageRepository.save(new ChatMessage(session, "USER", req.message()));

        // 아주 단순한 슬롯 추출(초기 MVP용): 문장에 포함되면 채움
        applySimpleSlots(session, req.message());

        // AI 응답 생성(현재 더미)
        String aiReply = aiClient.generateReply(req.message());

        // AI 메시지 저장
        messageRepository.save(new ChatMessage(session, "AI", aiReply));

        // 슬롯이 대충 다 차면 완료 처리 (임시)
        if (isReadyToComplete(session)) {
            session.complete();
        }

        return new ChatDtos.SendMessageResponse(session.getId(), aiReply);
    }

    @Transactional(readOnly = true)
    public ChatDtos.SessionStateResponse getState(Long sessionId) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "세션을 찾을 수 없습니다."));

        return new ChatDtos.SessionStateResponse(
                session.getId(),
                session.getStatus(),
                session.getPickupLocation(),
                session.getPickupDateTime(),
                session.getReturnDateTime(),
                session.getCarType()
        );
    }

    private void applySimpleSlots(ChatSession session, String message) {
        String m = message.toLowerCase(Locale.ROOT);

        String carType = null;
        if (m.contains("경차")) carType = "경차";
        else if (m.contains("소형")) carType = "소형";
        else if (m.contains("중형")) carType = "중형";
        else if (m.contains("대형")) carType = "대형";
        else if (m.contains("suv")) carType = "SUV";

        // 위치, 날짜는 지금은 단순히 “제주” 같은 키워드로만
        String pickupLocation = m.contains("제주") ? "제주" : null;

        // 날짜/시간 파싱은 나중에(지금은 문자열로 들어올 수 있게)
        session.applySlots(pickupLocation, null, null, carType);
    }

    private boolean isReadyToComplete(ChatSession session) {
        return session.getPickupLocation() != null && session.getCarType() != null;
    }
}
