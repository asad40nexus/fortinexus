package com.fn.fortyNexus.processor.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fn.fortyNexus.config.FathomServiceConfig;
import com.fn.fortyNexus.config.PromptServiceConfig;
import com.fn.fortyNexus.processor.IPromptServiceProcessor;
import com.fn.fortyNexus.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import okhttp3.*;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;


@Service
@RequiredArgsConstructor
public class PromptServiceProcessorImpl implements IPromptServiceProcessor {

    private final OkHttpClient okHttpClient;
    private final PromptServiceConfig promptServiceConfig;
    @Override
    public JsonNode getAssetRegistries(MultipartBody multipartBody) {
        String url = promptServiceConfig.getBaseUrl() + "/asset-registry/upload";

        Request request = new Request.Builder()
                .url(url)
                .post(multipartBody)
                .build();

        try (Response response = okHttpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected response: " + response);
            }
            // Parse JSON
            return JsonUtils.parse(response.body().string());
        } catch (Exception exp) {
            return null;
        }
    }

    private HttpHeaders prepareFileHeader() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        return headers;
    }
}
