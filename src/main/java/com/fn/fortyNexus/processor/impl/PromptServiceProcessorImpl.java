package com.fn.fortyNexus.processor.impl;

import com.fn.fortyNexus.config.FathomServiceConfig;
import com.fn.fortyNexus.config.PromptServiceConfig;
import com.fn.fortyNexus.processor.IPromptServiceProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;


@Service
@RequiredArgsConstructor
public class PromptServiceProcessorImpl implements IPromptServiceProcessor {

    private final RestTemplate restTemplate;
    private final PromptServiceConfig promptServiceConfig;
    @Override
    public Object getAssetRegistries(MultiValueMap<String, Object> request) {

        HttpEntity<MultiValueMap<String, Object>> requestEntity =
                new HttpEntity<>(request, prepareFileHeader());

        ResponseEntity<Object> response =
                restTemplate.postForEntity(promptServiceConfig.getBaseUrl(), requestEntity, Object.class);

        return response.getBody();
    }

    private HttpHeaders prepareFileHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        return headers;
    }
}
