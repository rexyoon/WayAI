package com.way.wayai.global.infra.ai;

import java.util.Map;

public interface AiClient {

    Map<String, Object> predictWeight(long userId, double weightKg);

}
