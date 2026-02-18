package com.thegarage.performance_garage.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "engine_specs")
@Data
@NoArgsConstructor
public class EngineSpec {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;
    private Integer horsepower;
    private Integer torque;

    @OneToOne(mappedBy = "engineSpec")
    @JsonIgnore
    private Car car;

    public EngineSpec(String type, Integer horsepower, Integer torque) {
        this.type = type;
        this.horsepower = horsepower;
        this.torque = torque;
    }
}
