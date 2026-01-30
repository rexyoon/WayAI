package com.way.wayai.global.config;

import com.way.wayai.global.infra.ai.AiClient;
import com.way.wayai.global.infra.ai.DummyAiClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public AiClient aiClient() {
        return new DummyAiClient();
    }
}
