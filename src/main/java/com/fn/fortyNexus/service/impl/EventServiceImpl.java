package com.fn.fortyNexus.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fn.fortyNexus.component.AssetUpdateNotifier;
import com.fn.fortyNexus.config.FathomServiceConfig;
import com.fn.fortyNexus.dao.AssetRegistryDao;
import com.fn.fortyNexus.dto.AssetRegistryDto;
import com.fn.fortyNexus.entity.AssetRegistry;
import com.fn.fortyNexus.mapper.AssetRegistryMapper;
import com.fn.fortyNexus.processor.IFathomServiceProcessor;
import com.fn.fortyNexus.processor.IPromptServiceProcessor;
import com.fn.fortyNexus.service.IEventService;
import com.fn.fortyNexus.utils.JsonUtils;
import lombok.RequiredArgsConstructor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements IEventService {

    private final IFathomServiceProcessor iFathomServiceProcessor;
    private final IPromptServiceProcessor iPromptServiceProcessor;
    private final AssetUpdateNotifier notifier;
    private final AssetRegistryDao assetRegistryDao;

    @Override
    public void processAssetRegistryEvent(Object payload, String webhookId, String timestamp) {
        final String transcript = iFathomServiceProcessor.getTranscriptFromEvent(payload, webhookId, timestamp);
        final MultipartBody file = buildMultipartBody(transcript);
        final JsonNode assets = iPromptServiceProcessor.getAssetRegistries(file);
        final List<AssetRegistryDto> assetRegistryDtoList = convertJsonNodeToAssetRegistryList(assets);
        final List<AssetRegistry> registries = AssetRegistryMapper.registries(assetRegistryDtoList);
        assetRegistryDao.saveAll(registries);
        notifier.broadcast(assetRegistryDtoList);
    }


    private MultipartBody buildMultipartBody(String transcriptText){
        // Create a temp file
        try {
            File tempFile = File.createTempFile("transcript", ".txt");
            Files.writeString(tempFile.toPath(), transcriptText);

            // Build multipart body
            MultipartBody.Builder builder = new MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart(
                            "file", // field name expected by server
                            tempFile.getName(),
                            RequestBody.create(tempFile, MediaType.parse("text/plain"))
                    );
            return builder.build();
        } catch (Exception exp) {
            return null;
        }

    }


    // TODO: move this util method to it's appropriate place
    public List<AssetRegistryDto> convertJsonNodeToAssetRegistryList(JsonNode contentNode) {
        List<AssetRegistryDto> assetList = new ArrayList<>();

        try {
            // If the content is a JSON array
            if (contentNode.isArray()) {
                for (JsonNode node : contentNode) {
                    AssetRegistryDto asset = JsonUtils.value(node, AssetRegistryDto.class);
                    assetList.add(asset);
                }
            }

            else if (contentNode.isObject()) {
                assetList.add(JsonUtils.value(contentNode, AssetRegistryDto.class));
            }
            // If the content is a string containing JSON
            else if (contentNode.isTextual()) {
                final String jsonString = contentNode.asText();
                JsonNode parsedNode = JsonUtils.parse(jsonString);

                if (parsedNode.isArray()) {
                    for (JsonNode node : parsedNode) {
                        AssetRegistryDto asset = JsonUtils.value(node, AssetRegistryDto.class);
                        assetList.add(asset);
                    }
                } else {
                    assetList.add(JsonUtils.value(contentNode, AssetRegistryDto.class));
                }
            }
        } catch (Exception e) {
            System.err.println("Error converting JsonNode to AssetRegistry list: " + e.getMessage());
            e.printStackTrace();
        }

        return assetList;
    }
}
