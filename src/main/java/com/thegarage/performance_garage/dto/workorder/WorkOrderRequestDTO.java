package com.thegarage.performance_garage.dto.workorder;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Set;

@Data
public class WorkOrderRequestDTO {

    @NotBlank(message = "Description cannot be blank")
    private String description;

    @NotBlank(message = "Status cannot be blank")
    private String status;

    // We only need the ID to link it to a car in the database!
    @NotNull(message = "Car ID is required to create a work order")
    private Long carId;

    // Optional list of diagnostic code IDs (like misfires or secondary air faults) to attach
    private Set<Long> diagnosticCodeIds;
}