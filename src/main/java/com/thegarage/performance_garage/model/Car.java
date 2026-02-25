package com.thegarage.performance_garage.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


//separate directories for each data models
//create a base data model and put duplicate annotations and duplicate fields inside this datamodel and extend that datamode in you entities

@Entity
@Table(name="cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) //use name of column in param it's nessasery
    private String make;
    @Column(nullable = false)
    private String model;
    private Integer productionYear;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL, orphanRemoval = true) // i gonna ask you about all this relations and annotations
    private List<DiagnosticCode> diagnosticCodes = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "engine_id", referencedColumnName = "id")
    private EngineSpec engineSpec;

    @OneToMany(mappedBy = "car", cascade = CascadeType.ALL)
    private List<WorkOrder> workOrders = new java.util.ArrayList<>();
}
