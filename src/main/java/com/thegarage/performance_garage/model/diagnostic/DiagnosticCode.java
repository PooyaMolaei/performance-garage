package com.thegarage.performance_garage.model.diagnostic;

import com.thegarage.performance_garage.model.base.BaseEntity;
import com.thegarage.performance_garage.model.workorder.WorkOrder;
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
@Table(name = "diagnostic_codes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "UPDATE diagnostic_codes SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
public class DiagnosticCode extends BaseEntity {
    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "description", nullable = false)
    private String description;

    @ManyToMany(mappedBy = "diagnosticCodes", fetch = FetchType.LAZY)
    private Set<WorkOrder> workOrders = new HashSet<>();

}
