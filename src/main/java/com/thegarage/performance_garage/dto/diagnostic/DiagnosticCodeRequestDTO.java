package com.thegarage.performance_garage.dto.diagnostic;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DiagnosticCodeRequestDTO {

    @NotBlank(message = "Code is required (e.g., P0302)")
    private String code;

    @NotBlank(message = "Description is required")
    private String description;
}