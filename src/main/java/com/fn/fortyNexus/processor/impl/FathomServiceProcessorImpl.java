package com.fn.fortyNexus.processor.impl;

import com.fn.fortyNexus.config.FathomServiceConfig;
import com.fn.fortyNexus.processor.IFathomServiceProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class FathomServiceProcessorImpl implements IFathomServiceProcessor {

    private final RestTemplate restTemplate;
    private final FathomServiceConfig fathomServiceConfig;


    @Override
    public String getTranscriptFromEvent(Object payload, String webhookId, String timestamp) {
        final String url = fathomServiceConfig.getBaseUrl() + "/meetings/new-meeting";
        HttpEntity<Object> entity = new HttpEntity<>(payload, prepareCustomHeader(webhookId, timestamp));
        ResponseEntity<String> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                String.class
        );
        return response.getBody();
    }

    private HttpHeaders prepareCustomHeader(String webhookId, String timestamp) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));
        Map<String, String> properties = new HashMap<>();
        properties.put("webhook-id", webhookId);
        properties.put("webhook-timestamp", timestamp);
        headers.setAll(properties);
        return headers;
    }
}
