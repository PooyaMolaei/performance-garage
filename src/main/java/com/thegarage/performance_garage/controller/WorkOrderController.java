package com.thegarage.performance_garage.controller;

import com.thegarage.performance_garage.dto.workorder.WorkOrderRequestDTO;
import com.thegarage.performance_garage.dto.workorder.WorkOrderResponseDTO;
import com.thegarage.performance_garage.service.workorder.WorkOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/work-orders")
@RequiredArgsConstructor
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    @PostMapping
    public ResponseEntity<WorkOrderResponseDTO> createWorkOrder(
            @Valid @RequestBody WorkOrderRequestDTO requestDTO) {
        WorkOrderResponseDTO response = workOrderService.createWorkOrder(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<WorkOrderResponseDTO>> getWorkOrders(
            @RequestParam(required = false) String status,
            Pageable pageable) {
        return ResponseEntity.ok(workOrderService.getWorkOrders(status, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WorkOrderResponseDTO> updateWorkOrder(
            @PathVariable Long id,
            @Valid @RequestBody WorkOrderRequestDTO requestDTO) {
        return ResponseEntity.ok(workOrderService.updateWorkOrder(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkOrder(@PathVariable Long id) {
        workOrderService.deleteWorkOrder(id);
        return ResponseEntity.noContent().build();
    }
}