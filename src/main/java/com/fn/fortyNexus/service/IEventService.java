package com.fn.fortyNexus.service;

public interface IEventService {
    public void processAssetRegistryEvent(Object payload, String webhookId, String timestamp);
}
