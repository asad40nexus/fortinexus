package com.fn.fortyNexus.processor;

import org.springframework.util.MultiValueMap;

public interface IPromptServiceProcessor {
    public Object getAssetRegistries(MultiValueMap<String, Object> request);
}
