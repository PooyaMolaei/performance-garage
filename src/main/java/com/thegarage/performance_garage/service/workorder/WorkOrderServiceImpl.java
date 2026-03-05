package com.thegarage.performance_garage.service.workorder;

import com.thegarage.performance_garage.dto.car.CarResponseDTO;
import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeResponseDTO;
import com.thegarage.performance_garage.dto.workorder.WorkOrderRequestDTO;
import com.thegarage.performance_garage.dto.workorder.WorkOrderResponseDTO;
import com.thegarage.performance_garage.model.car.Car;
import com.thegarage.performance_garage.model.diagnostic.DiagnosticCode;
import com.thegarage.performance_garage.model.workorder.WorkOrder;
import com.thegarage.performance_garage.repository.car.CarRepository;
import com.thegarage.performance_garage.repository.diagnostic.DiagnosticCodeRepository;
import com.thegarage.performance_garage.repository.workorder.WorkOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderRepository workOrderRepository;
    private final CarRepository carRepository;
    private final DiagnosticCodeRepository diagnosticCodeRepository;

    @Override
    public WorkOrderResponseDTO createWorkOrder(WorkOrderRequestDTO requestDTO) {
        WorkOrder workOrder = new WorkOrder();
        workOrder.setDescription(requestDTO.getDescription());
        workOrder.setStatus(requestDTO.getStatus());

        // 1. Find and link the Car
        Car car = carRepository.findById(requestDTO.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + requestDTO.getCarId()));
        workOrder.setCar(car);

        // 2. Find and link the Diagnostic Codes (if any were provided)
        if (requestDTO.getDiagnosticCodeIds() != null && !requestDTO.getDiagnosticCodeIds().isEmpty()) {
            List<DiagnosticCode> codes = diagnosticCodeRepository.findAllById(requestDTO.getDiagnosticCodeIds());
            workOrder.setDiagnosticCodes(new HashSet<>(codes));
        }

        WorkOrder savedWorkOrder = workOrderRepository.save(workOrder);
        return mapToResponseDTO(savedWorkOrder);
    }

    @Override
    public Page<WorkOrderResponseDTO> getWorkOrders(String status, Pageable pageable) {
        Page<WorkOrder> workOrderPage;
        if (status != null && !status.trim().isEmpty()) {
            workOrderPage = workOrderRepository.findByStatusIgnoreCase(status, pageable);
        } else {
            workOrderPage = workOrderRepository.findAll(pageable);
        }
        return workOrderPage.map(this::mapToResponseDTO);
    }

    @Override
    public WorkOrderResponseDTO updateWorkOrder(Long id, WorkOrderRequestDTO requestDTO) {
        WorkOrder existingWorkOrder = workOrderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Work Order not found"));

        existingWorkOrder.setDescription(requestDTO.getDescription());
        existingWorkOrder.setStatus(requestDTO.getStatus());

        Car car = carRepository.findById(requestDTO.getCarId())
                .orElseThrow(() -> new RuntimeException("Car not found"));
        existingWorkOrder.setCar(car);

        if (requestDTO.getDiagnosticCodeIds() != null) {
            List<DiagnosticCode> codes = diagnosticCodeRepository.findAllById(requestDTO.getDiagnosticCodeIds());
            existingWorkOrder.setDiagnosticCodes(new HashSet<>(codes));
        }

        WorkOrder updatedWorkOrder = workOrderRepository.save(existingWorkOrder);
        return mapToResponseDTO(updatedWorkOrder);
    }

    @Override
    public void deleteWorkOrder(Long id) {
        workOrderRepository.deleteById(id);
    }

    // --- Helper Methods to map nested DTOs ---
    private WorkOrderResponseDTO mapToResponseDTO(WorkOrder workOrder) {
        WorkOrderResponseDTO dto = new WorkOrderResponseDTO();
        dto.setId(workOrder.getId());
        dto.setDescription(workOrder.getDescription());
        dto.setStatus(workOrder.getStatus());

        // Map the Car Entity to a safe CarResponseDTO
        if (workOrder.getCar() != null) {
            CarResponseDTO carDTO = new CarResponseDTO();
            carDTO.setId(workOrder.getCar().getId());
            carDTO.setMake(workOrder.getCar().getMake());
            carDTO.setModel(workOrder.getCar().getModel());
            carDTO.setProductionYear(workOrder.getCar().getProductionYear());
            dto.setCar(carDTO);
        }

        // Map the DiagnosticCode Entities to safe DiagnosticCodeResponseDTOs
        if (workOrder.getDiagnosticCodes() != null) {
            Set<DiagnosticCodeResponseDTO> codeDTOs = workOrder.getDiagnosticCodes().stream().map(code -> {
                DiagnosticCodeResponseDTO codeDTO = new DiagnosticCodeResponseDTO();
                codeDTO.setId(code.getId());
                codeDTO.setCode(code.getCode());
                codeDTO.setDescription(code.getDescription());
                return codeDTO;
            }).collect(Collectors.toSet());
            dto.setDiagnosticCodes(codeDTOs);
        }

        return dto;
    }
}