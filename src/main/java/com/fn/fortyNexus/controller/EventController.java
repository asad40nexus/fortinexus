package com.fn.fortyNexus.controller;

import com.fn.fortyNexus.service.IEventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private final IEventService iEventService;

    @PostMapping("/new-meeting")
    public ResponseEntity<?> newMeetingEvent(
            @RequestBody Object payload,
            @RequestHeader("webhook-id") String webhookId,
            @RequestHeader("webhook-timestamp") String timestamp,
            @RequestHeader("webhook-signature") String signature
    ) {
        log.info("Webhook Received with id [{}] at [{}]", webhookId, timestamp);
        log.info("Payload [{}]", payload);
        log.info("signature [{}]", signature);

        iEventService.processAssetRegistryEvent(payload, webhookId, timestamp);
        // TODO: verify signature of webhook
        return ResponseEntity.ok("✅ Webhook received successfully");
    }
}
