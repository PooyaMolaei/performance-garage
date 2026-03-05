package com.thegarage.performance_garage.dto.workorder;

import com.thegarage.performance_garage.dto.car.CarResponseDTO;
import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeResponseDTO;
import lombok.Data;

import java.util.Set;

@Data
public class WorkOrderResponseDTO {
    private Long id;
    private String description;
    private String status;

    // We send back the full nested DTOs so the frontend can display the actual car and code details!
    private CarResponseDTO car;
    private Set<DiagnosticCodeResponseDTO> diagnosticCodes;
}