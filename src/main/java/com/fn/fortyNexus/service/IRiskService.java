package com.fn.fortyNexus.service;

import com.fn.fortyNexus.dto.RiskDto;
import com.fn.fortyNexus.dto.RiskResponseDto;

import java.util.List;

public interface IRiskService {

    RiskResponseDto create(RiskDto dto);

    RiskResponseDto createList(List<RiskDto> dtos);

    boolean updateRisk(String riskId, RiskDto dto);

    RiskDto fetchByRiskId(String riskId);

    List<RiskDto> fetchAllRisks();

    boolean deleteRisk(String riskId);
}
