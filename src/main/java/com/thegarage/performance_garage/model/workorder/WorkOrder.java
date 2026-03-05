package com.thegarage.performance_garage.model.workorder;

import com.thegarage.performance_garage.model.base.BaseEntity;
import com.thegarage.performance_garage.model.car.Car;
import com.thegarage.performance_garage.model.diagnostic.DiagnosticCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "work_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true, exclude = {"car", "diagnosticCodes"})
@SQLDelete(sql = "UPDATE work_orders SET is_deleted = true WHERE id=?")
@SQLRestriction("is_deleted = false")
public class WorkOrder extends BaseEntity {

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "work_order_diagnostic_codes",
            joinColumns = @JoinColumn(name = "work_order_id"),
            inverseJoinColumns = @JoinColumn(name = "diagnostic_code_id")
    )
    private Set<DiagnosticCode> diagnosticCodes = new HashSet<>();
}
