package com.fn.fortyNexus.enums;

import java.util.Arrays;

public enum AssetCategoryEnum {
    COMPANY_OWNED_LAPTOPS_WORKSTATIONS(
            "COMPANY_OWNED_LAPTOPS_WORKSTATIONS",
            "Company-owned laptops/workstations"
    ),
    COMPANY_OWNED_MOBILE_PHONES(
            "COMPANY_OWNED_MOBILE_PHONES",
            "Company-owned mobile phones"
    ),
    BYOD_LAPTOPS_WORKSTATIONS(
            "BYOD_LAPTOPS_WORKSTATIONS",
            "BYOD laptops/workstations"
    ),
    BYOD_MOBILE_PHONES(
            "BYOD_MOBILE_PHONES",
            "BYOD mobile phones"
    ),
    PHYSICAL_SERVER(
            "PHYSICAL_SERVER",
            "Physical Server"
    ),
    BUSINESS_SAAS(
            "BUSINESS_SAAS",
            "Business - SaaS"
    ),
    PROD_IAAS_INFRA(
            "PROD_IAAS_INFRA",
            "Prod-IaaS-Infra"
    ),
    DEV_IAAS_INFRA(
            "DEV_IAAS_INFRA",
            "Dev-IaaS-Infra"
    ),
    PROD_APP(
            "PROD_APP",
            "Prod-App"
    ),
    SOFTWARE(
            "SOFTWARE",
            "Software"
    );

    private final String key;
    private final String value;

    AssetCategoryEnum(String key, String value) {
        this.key = key;
        this.value = value;
    }

    /** DB-safe key */
    public String getKey() {
        return key;
    }

    /** UI / display value */
    public String getValue() {
        return value;
    }

    /** Reverse lookup by key */
    public static AssetCategoryEnum fromKey(String key) {
        return Arrays.stream(values())
                .filter(v -> v.key.equalsIgnoreCase(key))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid AssetGroup key: " + key));
    }

    /** Reverse lookup by value */
    public static AssetCategoryEnum fromValue(String value) {
        return Arrays.stream(values())
                .filter(v -> v.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid AssetGroup value: " + value));
    }
}
