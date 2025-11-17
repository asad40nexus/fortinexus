CREATE TABLE asset_registry
(
    id                        BIGINT AUTO_INCREMENT PRIMARY KEY,
    name                      VARCHAR(255),
    asset_category            VARCHAR(255),
    data_to_be_protected      VARCHAR(255),
    purpose                   VARCHAR(255),
    description               TEXT,
    critical_for_operation    VARCHAR(255),
    vendor_compliance         VARCHAR(255),
    type                      VARCHAR(255),
    multifactor_auth_provided VARCHAR(255),
    location                  VARCHAR(255),
    owner                     VARCHAR(255),
    custodian                 VARCHAR(255),
    classification            VARCHAR(255),
    confidentiality           VARCHAR(255),
    integrity                 VARCHAR(255),
    availability              VARCHAR(255),
    backup                    VARCHAR(255)
);
