package com.fn.fortyNexus.dto;

import lombok.Data;

import java.util.List;

@Data
public class AssetRegistryRequest {
    private List<AssetRegistryDto> assetRegistries;
}
