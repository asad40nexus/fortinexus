package com.fn.fortyNexus.controller;

import com.fn.fortyNexus.dto.AssetRegistryRequest;
import com.fn.fortyNexus.dto.AssetRegistryResponse;
import com.fn.fortyNexus.entity.AssetRegistry;
import com.fn.fortyNexus.service.IAssetRegistryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/asset-registry")
@RequiredArgsConstructor
@Slf4j
public class AssetRegistryController {

    private final IAssetRegistryService iAssetRegistryService;

    @PostMapping("/assets")
    public ResponseEntity<?> createAssets(AssetRegistryRequest request) {
        AssetRegistryResponse response = iAssetRegistryService.createAssetRegistries(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetRegistry> getAsset(@PathVariable Long id) {
        return ResponseEntity.ok(iAssetRegistryService.getAssetById(id));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<AssetRegistry>> getAllAssets() {
        // TODO: add pagination
        // TODO: get by user id
        return ResponseEntity.ok(iAssetRegistryService.getAllAssets());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<AssetRegistry> updateAsset(
            @PathVariable Long id,
            @RequestBody AssetRegistry assetRegistry) {
        return ResponseEntity.ok(iAssetRegistryService.updateAsset(id, assetRegistry));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAsset(@PathVariable Long id) {
        iAssetRegistryService.deleteAsset(id);
        return ResponseEntity.ok("Asset deleted successfully.");
    }

    // TODO: need to handle exceptions and flows properly
}
