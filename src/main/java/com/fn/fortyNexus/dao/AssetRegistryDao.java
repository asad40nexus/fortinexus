package com.fn.fortyNexus.dao;

import com.fn.fortyNexus.entity.AssetRegistry;
import com.fn.fortyNexus.repository.AssetRegistryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AssetRegistryDao {

    private final AssetRegistryRepository assetRegistryRepository;
    public Optional<AssetRegistry> findAssetById(Long id) {
        return assetRegistryRepository.findById(id);
    }

    public void save(AssetRegistry asset) {
        assetRegistryRepository.save(asset);
    }

    public void saveAll(List<AssetRegistry> assets) {
        assetRegistryRepository.saveAll(assets);
    }

    public void deleteAsset(Long id) {
        assetRegistryRepository.deleteById(id);
    }

    public AssetRegistry getAssetById(Long id) {
        return assetRegistryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asset not found with id: " + id));
    }

    public List<AssetRegistry> getAllAssets() {
        return assetRegistryRepository.findAll();
    }

}
