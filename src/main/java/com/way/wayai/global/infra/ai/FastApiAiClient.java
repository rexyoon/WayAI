package com.way.wayai.global.infra.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Profile;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
@Profile("dev") // or "prod"
public class FastApiAiClient implements AiClient {

    private final RestTemplate restTemplate;
    private final String baseUrl;

    public FastApiAiClient(
            RestTemplateBuilder builder,
            @Value("${ai.base-url}") String baseUrl
    ) {
        this.restTemplate = builder.build();
        this.baseUrl = baseUrl;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Map<String, Object> predictWeight(long userId, double weightKg) {
        String url = baseUrl + "/predict";

        Map<String, Object> body = Map.of(
                "user_id", userId,
                "weight_kg", weightKg
        );

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(url, request, Map.class);

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new IllegalStateException("AI server call failed");
        }

        return response.getBody();
    }
}
