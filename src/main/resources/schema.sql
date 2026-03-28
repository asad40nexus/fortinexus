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


CREATE TABLE risks
(
    id                    BIGINT PRIMARY KEY AUTO_INCREMENT,

    risk_id               VARCHAR(36),
    asset_category        VARCHAR(150) NOT NULL,
    data_type             VARCHAR(150),
    threat_code           VARCHAR(50),
    threat                VARCHAR(1000),
    vulnerability_code    VARCHAR(50),
    vulnerability         VARCHAR(1000),
    risk_description      VARCHAR(2000),

    risk_impact_group     VARCHAR(150),
    cia                   VARCHAR(50),

    best_practice         VARCHAR(2000),
    existing_controls     VARCHAR(2000),

    control_effectiveness VARCHAR(150),
    ce_score              INT,

    probability           INT,
    impact                INT,
    initial_risk_score    INT,

    risk_treatment        VARCHAR(150),
    risk_treatment_action VARCHAR(2000),

    comments              VARCHAR(2000),

    iso_rules             VARCHAR(2000),

    residual_ce_after_rta INT,
    residual_probability  INT,
    residual_impact       INT,
    residual_risk_score   INT,

    risk_owner            VARCHAR(150),
    rta_status            VARCHAR(100),

    created_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at            TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
ALTER TABLE risks
    ADD CONSTRAINT uq_risks_threat_vuln_asset
        UNIQUE (threat_code, vulnerability_code, asset_category);

CREATE TABLE asset_risk_mapping
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,

    asset_id         BIGINT NOT NULL,
    risk_id          BIGINT NOT NULL,

    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_arm_asset
        FOREIGN KEY (asset_id)
            REFERENCES asset_registry(id)
            ON DELETE CASCADE,

    CONSTRAINT fk_arm_risk
        FOREIGN KEY (risk_id)
            REFERENCES risks(id)
            ON DELETE CASCADE,

    CONSTRAINT uq_asset_risk UNIQUE (asset_id, risk_id)
);
