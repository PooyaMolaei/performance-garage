package com.thegarage.performance_garage.model.car;

import com.thegarage.performance_garage.model.base.BaseEntity;
import com.thegarage.performance_garage.model.engine.EngineSpec;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name="cars")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, exclude = "engineSpec")
@SQLDelete(sql = "UPDATE cars SET is_deleted = true WHERE id=?")
@SQLRestriction("is_deleted = false")
public class Car extends BaseEntity {

    @Column(name = "make", nullable = false)
    private String make;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "production_year", nullable = false)
    private Integer productionYear;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "engine_spec_id", referencedColumnName = "id")
    private EngineSpec engineSpec;
}
