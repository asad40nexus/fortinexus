package com.fn.fortyNexus.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiskDto {

    /** Asset information */
    private String assetCategory;
    private String dataType;

    /** Risk definition */
    private String threat;
    private String vulnerability;
    private String riskDescription;
    private String riskImpactGroup;

    /** Security dimensions */
    private String cia;

    /** Controls */
    private String bestPractice;
    private String existingControls;
    private String controlEffectiveness;
    private Integer ceScore;

    /** Risk scoring */
    private Integer probability;
    private Integer impact;
    private Integer initialRiskScore;

    /** Risk treatment */
    private String riskTreatment;
    private String riskTreatmentAction; // RTA
    private String comments;

    /** Compliance */
    private String isoRules;

    /** Residual risk */
    private Integer residualCeAfterRta;
    private Integer residualProbability;
    private Integer residualImpact;
    private Integer residualRiskScore;

    /** Ownership & status */
    private String riskOwner;
    private String rtaStatus;
}
