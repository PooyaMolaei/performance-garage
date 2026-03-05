package com.thegarage.performance_garage.dto.diagnostic;

import lombok.Data;

@Data
public class DiagnosticCodeResponseDTO {
    private Long id;
    private String code;
    private String description;
}