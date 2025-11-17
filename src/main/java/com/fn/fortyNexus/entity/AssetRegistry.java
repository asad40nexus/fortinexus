package com.fn.fortyNexus.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "asset_registry")
@Data
public class AssetRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String assetCategory;
    private String dataToBeProtected;
    private String purpose;

    @Column(columnDefinition = "TEXT")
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
