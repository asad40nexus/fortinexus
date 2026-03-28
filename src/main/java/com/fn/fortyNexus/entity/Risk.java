package com.fn.fortyNexus.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "risks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Risk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String riskId;

    private String assetCategory;
    private String dataType;

    @Column(length = 1000)
    private String threat;

    @Column(length = 1000)
    private String vulnerability;

    @Column(length = 2000)
    private String riskDescription;

    private String riskImpactGroup;
    private String cia;

    @Column(length = 2000)
    private String bestPractice;

    @Column(length = 2000)
    private String existingControls;

    private String controlEffectiveness;
    private Integer ceScore;

    private Integer probability;
    private Integer impact;
    private Integer initialRiskScore;

    private String riskTreatment;

    @Column(length = 2000)
    private String riskTreatmentAction;

    @Column(length = 2000)
    private String comments;

    private String isoRules;

    private Integer residualCeAfterRta;
    private Integer residualProbability;
    private Integer residualImpact;
    private Integer residualRiskScore;

    private String riskOwner;
    private String rtaStatus;

    @ManyToMany(mappedBy = "risks")
    private Set<AssetRegistry> assets = new HashSet<>();
}
