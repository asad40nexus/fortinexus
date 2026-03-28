package com.fn.fortyNexus.controller;

import com.fn.fortyNexus.service.IAssetRiskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/asset-risk")
@RequiredArgsConstructor
public class AssetRiskController {

    private final IAssetRiskService iAssetRiskService;

    @PostMapping("/{assetId}/risks/{riskId}")
    public ResponseEntity<String> linkRiskToAsset(
            @PathVariable Long assetId,
            @PathVariable Long riskId) {
        log.info("==== IN AssetRiskController====  linkRiskToAsset");
        iAssetRiskService.linkRiskToAsset(assetId, riskId);
        return ResponseEntity.ok("Risk linked to asset successfully");
    }
}
