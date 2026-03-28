package com.fn.fortyNexus.mapper;

import com.fn.fortyNexus.dto.RiskDto;
import com.fn.fortyNexus.entity.Risk;

public class RiskMapper {
    public static Risk toEntity(RiskDto dto) {
        return Risk.builder()
                .assetCategory(dto.getAssetCategory())
                .dataType(dto.getDataType())
                .threat(dto.getThreat())
                .vulnerability(dto.getVulnerability())
                .riskDescription(dto.getRiskDescription())
                .riskImpactGroup(dto.getRiskImpactGroup())
                .cia(dto.getCia())
                .bestPractice(dto.getBestPractice())
                .existingControls(dto.getExistingControls())
                .controlEffectiveness(dto.getControlEffectiveness())
                .ceScore(dto.getCeScore())
                .probability(dto.getProbability())
                .impact(dto.getImpact())
                .initialRiskScore(dto.getInitialRiskScore())
                .riskTreatment(dto.getRiskTreatment())
                .riskTreatmentAction(dto.getRiskTreatmentAction())
                .comments(dto.getComments())
                .isoRules(dto.getIsoRules())
                .residualCeAfterRta(dto.getResidualCeAfterRta())
                .residualProbability(dto.getResidualProbability())
                .residualImpact(dto.getResidualImpact())
                .residualRiskScore(dto.getResidualRiskScore())
                .riskOwner(dto.getRiskOwner())
                .rtaStatus(dto.getRtaStatus())
                .build();
    }

    public static RiskDto toDto(Risk entity) {
        return RiskDto.builder()
                .assetCategory(entity.getAssetCategory())
                .dataType(entity.getDataType())
                .threat(entity.getThreat())
                .vulnerability(entity.getVulnerability())
                .riskDescription(entity.getRiskDescription())
                .riskImpactGroup(entity.getRiskImpactGroup())
                .cia(entity.getCia())
                .bestPractice(entity.getBestPractice())
                .existingControls(entity.getExistingControls())
                .controlEffectiveness(entity.getControlEffectiveness())
                .ceScore(entity.getCeScore())
                .probability(entity.getProbability())
                .impact(entity.getImpact())
                .initialRiskScore(entity.getInitialRiskScore())
                .riskTreatment(entity.getRiskTreatment())
                .riskTreatmentAction(entity.getRiskTreatmentAction())
                .comments(entity.getComments())
                .isoRules(entity.getIsoRules())
                .residualCeAfterRta(entity.getResidualCeAfterRta())
                .residualProbability(entity.getResidualProbability())
                .residualImpact(entity.getResidualImpact())
                .residualRiskScore(entity.getResidualRiskScore())
                .riskOwner(entity.getRiskOwner())
                .rtaStatus(entity.getRtaStatus())
                .build();
    }
}
