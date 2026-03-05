package com.thegarage.performance_garage.service.workorder;

import com.thegarage.performance_garage.dto.workorder.WorkOrderRequestDTO;
import com.thegarage.performance_garage.dto.workorder.WorkOrderResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface WorkOrderService {
    WorkOrderResponseDTO createWorkOrder(WorkOrderRequestDTO requestDTO);
    Page<WorkOrderResponseDTO> getWorkOrders(String status, Pageable pageable);
    WorkOrderResponseDTO updateWorkOrder(Long id, WorkOrderRequestDTO requestDTO);
    void deleteWorkOrder(Long id);
}