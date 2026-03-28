package com.fn.fortyNexus.service.impl;

import com.fn.fortyNexus.constants.ApplicationConstants;
import com.fn.fortyNexus.dto.RiskDto;
import com.fn.fortyNexus.dto.RiskResponseDto;
import com.fn.fortyNexus.entity.Risk;
import com.fn.fortyNexus.exception.ResourceNotFoundException;
import com.fn.fortyNexus.mapper.RiskMapper;
import com.fn.fortyNexus.repository.RiskRepository;
import com.fn.fortyNexus.service.IRiskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RiskServiceImpl implements IRiskService {

    private final RiskRepository riskRepository;

    @Override
    public RiskResponseDto create(RiskDto dto) {
        final Risk entity = RiskMapper.toEntity(dto);
        entity.setRiskId(UUID.randomUUID().toString());
        riskRepository.save(entity);
        return new RiskResponseDto(ApplicationConstants.STATUS_201, ApplicationConstants.RISK_MESSAGE_201);
    }

    @Override
    public RiskResponseDto createList(List<RiskDto> dtos) {

        for(RiskDto dto: dtos) {
            final Risk entity = RiskMapper.toEntity(dto);
            entity.setRiskId(UUID.randomUUID().toString());
            riskRepository.save(entity);
        }
        return new RiskResponseDto(ApplicationConstants.STATUS_201, ApplicationConstants.RISK_BULK_MESSAGE_201 + " Total ["+dtos.size()+"]" );
    }

    @Override
    public boolean updateRisk(String riskId, RiskDto dto) {
        boolean isUpdated = false;
        if(dto != null) {
            Risk entity = riskRepository.findByRiskId(riskId)
                    .orElseThrow(() -> new ResourceNotFoundException("Risk", "riskId", riskId));

            Risk updated =
                    RiskMapper.toEntity(dto);
            updated.setId(entity.getId());

            riskRepository.save(updated);
            RiskMapper.toDto(entity);
            isUpdated = true;
        }
        return isUpdated;
    }

    @Override
    public RiskDto fetchByRiskId(String riskId) {
        Optional<Risk> risk = riskRepository.findByRiskId(riskId);
        if(risk.isEmpty()){
            throw new ResourceNotFoundException("Risk", "riskId", riskId);
        }
        return RiskMapper.toDto(risk.get());
    }

    @Override
    public List<RiskDto> fetchAllRisks() {
        List<Risk> risks = riskRepository.findAll();
        if(risks.isEmpty()) {
            throw new ResourceNotFoundException("Risk", "riskId", "Risks");
        }
        return riskRepository.findAll()
                .stream()
                .map(RiskMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public boolean deleteRisk(String riskId) {
        Optional<Risk> risk = riskRepository.findByRiskId(riskId);
        if(risk.isEmpty()){
            throw new ResourceNotFoundException("Risk", "riskId", riskId);
        }
        riskRepository.delete(risk.get());
        return true;
    }
}
