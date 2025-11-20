package com.fn.fortyNexus.service;

import com.fn.fortyNexus.dto.AssetRegistryDto;
import com.fn.fortyNexus.dto.AssetRegistryRequest;
import com.fn.fortyNexus.dto.AssetRegistryResponse;
import com.fn.fortyNexus.entity.AssetRegistry;

import java.util.List;

public interface IAssetRegistryService {

    AssetRegistryResponse createAssetRegistries(AssetRegistryRequest request);

    AssetRegistry createAssetRegistry(AssetRegistryDto assetRegistryDto);

    AssetRegistry updateAsset(Long id, AssetRegistry assetRegistry);

    void deleteAsset(Long id);

    AssetRegistry getAssetById(Long id);

    List<AssetRegistry> getAllAssets();
}
