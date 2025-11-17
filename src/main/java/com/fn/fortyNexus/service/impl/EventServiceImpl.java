package com.fn.fortyNexus.service.impl;

import com.fn.fortyNexus.config.FathomServiceConfig;
import com.fn.fortyNexus.processor.IFathomServiceProcessor;
import com.fn.fortyNexus.processor.IPromptServiceProcessor;
import com.fn.fortyNexus.service.IEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService {

    private final IFathomServiceProcessor iFathomServiceProcessor;
    private final IPromptServiceProcessor iPromptServiceProcessor;
    @Override
    public void processAssetRegistryEvent(Object payload, String webhookId, String timestamp) {
        final String transcript = iFathomServiceProcessor.getTranscriptFromEvent(payload, webhookId, timestamp);
        final MultiValueMap<String, Object> file = getFile(transcript);
        final Object assets = iPromptServiceProcessor.getAssetRegistries(file);
        // TODO: save assets in database
        // TODO: Notify through broadcast on front end that assets are processed.
    }

    private MultiValueMap<String, Object> getFile(final String transcriptText) {
        byte[] bytes = transcriptText.getBytes(StandardCharsets.UTF_8);

        ByteArrayResource resource = new ByteArrayResource(bytes);

        MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
        body.add("file", resource);
        return body;
    }
}
