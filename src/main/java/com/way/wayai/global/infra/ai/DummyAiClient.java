package com.way.wayai.global.infra.ai;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Profile("local")
public class DummyAiClient implements AiClient {

    @Override
    public Map<String, Object> predictWeight(long userId, double weightKg) {
        return Map.of(
                "user_id", userId,
                "input_weight_kg", weightKg,
                "message", "더미 AI 응답 (Python 미연결)"
        );
    }
}
