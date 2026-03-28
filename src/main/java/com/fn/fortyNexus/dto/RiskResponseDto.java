package com.fn.fortyNexus.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RiskResponseDto {
    private String statusCode;

    private String statusMessage;
}
