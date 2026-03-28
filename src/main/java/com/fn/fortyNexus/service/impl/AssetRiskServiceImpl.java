package com.fn.fortyNexus.service.impl;

import com.fn.fortyNexus.entity.AssetRegistry;
import com.fn.fortyNexus.entity.Risk;
import com.fn.fortyNexus.repository.AssetRegistryRepository;
import com.fn.fortyNexus.repository.RiskRepository;
import com.fn.fortyNexus.service.IAssetRiskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class AssetRiskServiceImpl implements IAssetRiskService {

    private final AssetRegistryRepository assetRegistryRepository;
    private final RiskRepository riskRepository;

    public void linkRiskToAsset(Long assetId, Long riskId) {
        log.info("Linking risk id [{}] with asset registry id [{}] ", riskId, assetId);
        AssetRegistry asset = assetRegistryRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        Risk risk = riskRepository.findById(riskId)
                .orElseThrow(() -> new RuntimeException("Risk not found"));

        asset.getRisks().add(risk);

        assetRegistryRepository.save(asset);
        log.info("Risk [{}] and asset [{}] linked successfully", riskId, assetId);
    }

}
