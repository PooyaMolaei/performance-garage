package com.thegarage.performance_garage.dto.car;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CarRequestDTO {
    @NotBlank(message = "Make can not be blank!")
    private String make;

    @NotBlank(message = "Model can not be blank!")
    private String model;

    @NotNull(message = "productoin year is required!")
    @Min(value = 1886, message = "Year must be valid!")
    private Integer productionYear;
}
