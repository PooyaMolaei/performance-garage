package com.thegarage.performance_garage.model.engine;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.thegarage.performance_garage.model.base.BaseEntity;
import com.thegarage.performance_garage.model.car.Car;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

@Entity
@Table(name = "engine_specs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, exclude = "car")
@SQLDelete(sql = "UPDATE engine_specs SET is_deleted = true WHERE id=?")
@SQLRestriction("is_deleted = false")
public class EngineSpec extends BaseEntity {

    private String type;
    private Integer horsepower;
    private Integer torque;

    @OneToOne(mappedBy = "engineSpec")
    @JsonIgnore
    private Car car;
}
