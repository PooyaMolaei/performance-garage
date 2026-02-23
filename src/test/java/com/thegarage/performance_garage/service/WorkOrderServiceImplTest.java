package com.thegarage.performance_garage.service;

import com.thegarage.performance_garage.model.Car;
import com.thegarage.performance_garage.model.JobStatus;
import com.thegarage.performance_garage.model.WorkOrder;
import com.thegarage.performance_garage.repository.CarRepository;
import com.thegarage.performance_garage.repository.WorkOrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class WorkOrderServiceImplTest {

    @Mock
    private WorkOrderRepository workOrderRepository;
    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private WorkOrderServiceImpl workOrderService;

    @Test
    void createJob_ShouldReturnNewWorkOrder_WhenCarExists() {
        Long carId = 1L;
        Car fakeCar = new Car();
        fakeCar.setId(carId);
        fakeCar.setMake("Audi");

        WorkOrder expectedJob = new WorkOrder("Fix brakes", JobStatus.IN_QUEUE);
        expectedJob.setCar(fakeCar);

        when(carRepository.findById(carId)).thenReturn(Optional.of(fakeCar));
        when(workOrderRepository.save(any(WorkOrder.class))).thenReturn(expectedJob);

        WorkOrder result = workOrderService.createJob(carId, "Fix brakes");

        assertNotNull(result);
        assertEquals(JobStatus.IN_QUEUE, result.getStatus());
        assertEquals("Fix brakes", result.getJobDescription());

        verify(carRepository, times(1)).findById(carId);
        verify(workOrderRepository, times(1)).save(any(WorkOrder.class));
    }

    @Test
    void createJob_ShouldThrowException_WhenCarDoesNotExist() {
        Long ghostCarId = 99L;

        when(carRepository.findById(ghostCarId)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            workOrderService.createJob(ghostCarId, "Oil change on ghost car");
        });

        assertEquals("Car not found!", exception.getMessage());

        verify(workOrderRepository, never()).save(any(WorkOrder.class));
    }
}
