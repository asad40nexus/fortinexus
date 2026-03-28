package com.fn.fortyNexus.enums;

public enum ThreatCodeEnum {
    THREAT_LPT_001("Unauthorized access to data stored on laptop"),
    THREAT_BYOD_001("Unauthorized access to data stored on BYOD devices"),
    THREAD_BYOD_002("Unauthorized access to data stored on the BYOD phones"),
    THREAT_SYS_001("Unauthorized access to business systems"),
    THREAT_CLOUD_001("Unauthorized access to IaaS");
    private final String description;

    ThreatCodeEnum(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
