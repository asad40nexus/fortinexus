package com.fn.fortyNexus.processor;

import com.fasterxml.jackson.databind.JsonNode;
import okhttp3.MultipartBody;
import org.springframework.util.MultiValueMap;

public interface IPromptServiceProcessor {
    public JsonNode getAssetRegistries(MultipartBody request);
}
