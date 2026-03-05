package com.thegarage.performance_garage.dto.car;

import lombok.Data;

@Data
public class CarResponseDTO {
    private Long id;
    private String make;
    private String model;
    private Integer productionYear;
}