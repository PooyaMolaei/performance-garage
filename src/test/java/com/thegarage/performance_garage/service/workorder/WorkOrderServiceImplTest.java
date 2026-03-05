package com.thegarage.performance_garage.service.workorder;

import com.thegarage.performance_garage.dto.workorder.WorkOrderRequestDTO;
import com.thegarage.performance_garage.dto.workorder.WorkOrderResponseDTO;
import com.thegarage.performance_garage.model.car.Car;
import com.thegarage.performance_garage.model.workorder.WorkOrder;
import com.thegarage.performance_garage.repository.car.CarRepository;
import com.thegarage.performance_garage.repository.diagnostic.DiagnosticCodeRepository;
import com.thegarage.performance_garage.repository.workorder.WorkOrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class WorkOrderServiceImplTest {


    @Mock
    private WorkOrderRepository workOrderRepository;

    @Mock
    private CarRepository carRepository;

    @Mock
    private DiagnosticCodeRepository diagnosticCodeRepository;


    @InjectMocks
    private WorkOrderServiceImpl workOrderService;

    private Car testCar;
    private WorkOrderRequestDTO requestDTO;
    private WorkOrder savedWorkOrder;

    @BeforeEach
    void setUp() {

        testCar = new Car();
        testCar.setId(1L);
        testCar.setMake("Chevrolet");
        testCar.setModel("Nova");


        requestDTO = new WorkOrderRequestDTO();
        requestDTO.setDescription("Engine misfire");
        requestDTO.setStatus("IN_PROGRESS");
        requestDTO.setCarId(1L);


        savedWorkOrder = new WorkOrder();
        savedWorkOrder.setId(100L);
        savedWorkOrder.setDescription("Engine misfire");
        savedWorkOrder.setStatus("IN_PROGRESS");
        savedWorkOrder.setCar(testCar);
    }

    @Test
    void createWorkOrder_Success() {

        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));
        when(workOrderRepository.save(any(WorkOrder.class))).thenReturn(savedWorkOrder);


        WorkOrderResponseDTO response = workOrderService.createWorkOrder(requestDTO);


        assertNotNull(response);
        assertEquals(100L, response.getId());
        assertEquals("Engine misfire", response.getDescription());
        assertEquals("Chevrolet", response.getCar().getMake());


        verify(workOrderRepository, times(1)).save(any(WorkOrder.class));
    }

    @Test
    void createWorkOrder_CarNotFound_ThrowsException() {

        when(carRepository.findById(99L)).thenReturn(Optional.empty());

        requestDTO.setCarId(99L);


        Exception exception = assertThrows(RuntimeException.class, () -> {
            workOrderService.createWorkOrder(requestDTO);
        });

        assertTrue(exception.getMessage().contains("Car not found"));

        // Verify we NEVER tried to save a bad work order to the database
        verify(workOrderRepository, never()).save(any(WorkOrder.class));
    }
}