package com.fn.fortyNexus.service.impl;

import com.fn.fortyNexus.dao.AssetRegistryDao;
import com.fn.fortyNexus.dto.AssetRegistryDto;
import com.fn.fortyNexus.dto.AssetRegistryRequest;
import com.fn.fortyNexus.dto.AssetRegistryResponse;
import com.fn.fortyNexus.entity.AssetRegistry;
import com.fn.fortyNexus.repository.AssetRegistryRepository;
import com.fn.fortyNexus.service.IAssetRegistryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AssetRegistryServiceImpl implements IAssetRegistryService {

    private final AssetRegistryDao assetRegistryDao;
    @Override
    public AssetRegistryResponse createAssetRegistries(AssetRegistryRequest request) {
        // TODO: map and persist records in db
        return null;
    }

    @Override
    public AssetRegistry createAssetRegistry(AssetRegistryDto assetRegistryDto) {
        AssetRegistry asset = new AssetRegistry();
        BeanUtils.copyProperties(assetRegistryDto, asset);
        assetRegistryDao.save(asset);
        return asset;
    }

    @Override
    public AssetRegistry updateAsset(Long id, AssetRegistry updatedAsset) {
        Optional<AssetRegistry> assetRegistry = assetRegistryDao.findAssetById(id);
        if(assetRegistry.isPresent()) {
            AssetRegistry asset = assetRegistry.get();
            asset.setName(updatedAsset.getName());
            asset.setAssetCategory(updatedAsset.getAssetCategory());
            asset.setDataToBeProtected(updatedAsset.getDataToBeProtected());
            asset.setPurpose(updatedAsset.getPurpose());
            asset.setDescription(updatedAsset.getDescription());
            asset.setCriticalForOperation(updatedAsset.getCriticalForOperation());
            asset.setVendorCompliance(updatedAsset.getVendorCompliance());
            asset.setType(updatedAsset.getType());
            asset.setMultifactorAuthProvided(updatedAsset.getMultifactorAuthProvided());
            asset.setLocation(updatedAsset.getLocation());
            asset.setOwner(updatedAsset.getOwner());
            asset.setCustodian(updatedAsset.getCustodian());
            asset.setClassification(updatedAsset.getClassification());
            asset.setConfidentiality(updatedAsset.getConfidentiality());
            asset.setIntegrity(updatedAsset.getIntegrity());
            asset.setAvailability(updatedAsset.getAvailability());
            asset.setBackup(updatedAsset.getBackup());
            assetRegistryDao.save(asset);
            return asset;
        } else {
            throw new RuntimeException("Asset not found with id: " + id);
        }
    }

    @Override
    public void deleteAsset(Long id) {
        assetRegistryDao.deleteAsset(id);
    }

    @Override
    public AssetRegistry getAssetById(Long id) {
        return assetRegistryDao.getAssetById(id);
    }

    @Override
    public List<AssetRegistry> getAllAssets() {
        return assetRegistryDao.getAllAssets();
    }
}
