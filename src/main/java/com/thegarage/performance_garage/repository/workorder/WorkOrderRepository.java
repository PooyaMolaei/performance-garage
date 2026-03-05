package com.thegarage.performance_garage.repository.workorder;

import com.thegarage.performance_garage.model.workorder.WorkOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {
    Page<WorkOrder> findByStatusIgnoreCase(String status, Pageable pageable);
}
