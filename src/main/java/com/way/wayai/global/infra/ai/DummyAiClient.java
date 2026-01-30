package com.way.wayai.global.infra.ai;

import org.springframework.stereotype.Component;

@Component
public class DummyAiClient implements AiClient {

    @Override
    public String generateReply(String userMessage) {
        return "더미 AI 응답: \"" + userMessage + "\" 요청 확인. (실제 AI 연결은 나중에)";
    }
}
