package com.fn.fortyNexus.component;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class AssetUpdateNotifier {

    private final SimpMessagingTemplate messagingTemplate;

    public AssetUpdateNotifier(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void broadcast(Object payload) {
        messagingTemplate.convertAndSend("/topic/asset-updates", payload);
    }
}
