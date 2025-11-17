package com.fn.fortyNexus.processor;

public interface IFathomServiceProcessor {

    public String getTranscriptFromEvent(Object payload, String webhookId, String timestamp);
}
