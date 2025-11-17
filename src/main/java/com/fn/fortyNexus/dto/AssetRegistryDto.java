package com.fn.fortyNexus.dto;

import lombok.Data;

@Data
public class AssetRegistryDto {
    private String name;
    private String assetCategory;
    private String dataToBeProtected;
    private String purpose;
    private String description;
    private String criticalForOperation;
    private String vendorCompliance;
    private String type;
    private String multifactorAuthProvided;
    private String location;
    private String owner;
    private String custodian;
    private String classification;
    private String confidentiality;
    private String integrity;
    private String availability;
    private String backup;
}
