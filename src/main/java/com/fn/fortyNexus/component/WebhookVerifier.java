package com.fn.fortyNexus.component;

import com.fn.fortyNexus.config.WebhookConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static com.fn.fortyNexus.constants.ApplicationConstants.HMAC_SHA256;

@Component
@Slf4j
@RequiredArgsConstructor
public class WebhookVerifier {

    private final WebhookConfig webhookConfig;

    public boolean verifySignature(String timestamp, String body, String signatureHeader) {
        try {
            if (signatureHeader == null || !signatureHeader.contains(",")) {
                return false;
            }
            String[] parts = signatureHeader.split(",", 2);
            String version = parts[0].trim();
            String receivedSignature = parts[1].trim();

            Mac hmac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec keySpec = new SecretKeySpec(webhookConfig.getWebhookSecret().getBytes(StandardCharsets.UTF_8), HMAC_SHA256);
            hmac.init(keySpec);

            String payload= timestamp + "." + body;
            byte[] hash = hmac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            String computedSignature = Base64.getEncoder().encodeToString(hash);

            log.info("✅ Computed Signature (Base64): [{}]", computedSignature);
            log.info("🟨 Received Signature: [{}]", receivedSignature);

            for (String s : receivedSignature.split(" ")) {
                if (s.trim().equals(computedSignature)) {
                    return true;
                }
            }
            return false;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}

