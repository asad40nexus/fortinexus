package com.fn.fortyNexus.controller;

import com.fn.fortyNexus.constants.ApplicationConstants;
import com.fn.fortyNexus.dto.RiskDto;
import com.fn.fortyNexus.dto.RiskResponseDto;
import com.fn.fortyNexus.service.IRiskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/risk")
@RequiredArgsConstructor
@Slf4j
public class RiskController {
    private final IRiskService riskService;


    @PostMapping("/create/list")
    public ResponseEntity<RiskResponseDto> createRisk(
            @RequestBody List<RiskDto> dtos) {
        RiskResponseDto response =  riskService.createList(dtos);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** CREATE */
    @PostMapping("/create")
    public ResponseEntity<RiskResponseDto> createRisk(
            @RequestBody RiskDto dto) {
        RiskResponseDto response =  riskService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** UPDATE */
    @PutMapping("/update/{id}")
    public boolean updateRisk(
            @PathVariable String id,
            @RequestBody RiskDto dto) {
        return riskService.updateRisk(id, dto);
    }

    /** GET BY ID */
    @GetMapping("/riskId/{id}")
    public RiskDto getRisk(
            @PathVariable String id) {
        return riskService.fetchByRiskId(id);
    }

    /** GET ALL */
    @GetMapping
    public List<RiskDto> getAllRisks() {
        return riskService.fetchAllRisks();
    }

    /** DELETE */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<RiskResponseDto> deleteRisk(@PathVariable String id) {
        final boolean isDeleted = riskService.deleteRisk(id);
        if(isDeleted) {
            return ResponseEntity.status(HttpStatus.OK).body(new RiskResponseDto(ApplicationConstants.STATUS_200, ApplicationConstants.MESSAGE_200));
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new RiskResponseDto(ApplicationConstants.STATUS_417, ApplicationConstants.MESSAGE_417_DELETE));
        }
    }
}
