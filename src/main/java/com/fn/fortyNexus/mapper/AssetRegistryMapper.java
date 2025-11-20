package com.fn.fortyNexus.mapper;

import com.fn.fortyNexus.dto.AssetRegistryDto;
import com.fn.fortyNexus.entity.AssetRegistry;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.List;

public class AssetRegistryMapper {

    public static List<AssetRegistry> registries(List<AssetRegistryDto> dtos) {
        List<AssetRegistry> registries = new ArrayList<>();
        dtos.forEach(dto -> {
            registries.add(AssetRegistryMapper.mapToAssetRegistry(dto));
        });
        return registries;
    }
    private static AssetRegistry mapToAssetRegistry(AssetRegistryDto assetRegistryDto) {
        AssetRegistry assetRegistry = new AssetRegistry();
        BeanUtils.copyProperties(assetRegistryDto, assetRegistry);
        return assetRegistry;
    }
}
