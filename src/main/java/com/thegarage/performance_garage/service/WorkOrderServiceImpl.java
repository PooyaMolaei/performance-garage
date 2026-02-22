package com.thegarage.performance_garage.service;

import com.thegarage.performance_garage.model.Car;
import com.thegarage.performance_garage.model.JobStatus;
import com.thegarage.performance_garage.model.WorkOrder;
import com.thegarage.performance_garage.repository.CarRepository;
import com.thegarage.performance_garage.repository.WorkOrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class WorkOrderServiceImpl implements WorkOrderService {
    private final WorkOrderRepository workOrderRepository;
    private final CarRepository carRepository;

    public WorkOrderServiceImpl(WorkOrderRepository workOrderRepository, CarRepository carRepository) {
        this.workOrderRepository = workOrderRepository;
        this.carRepository = carRepository;
    }


    @Transactional
    public WorkOrder createJob(Long carId, String description) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found!"));
        WorkOrder newJob = new WorkOrder(description, JobStatus.IN_QUEUE);
        newJob.setCar(car);

        return workOrderRepository.save(newJob);
    }


    @Transactional
    public WorkOrder updateJobStatus(Long workOrderId, JobStatus newStatus) {
        WorkOrder job = workOrderRepository.findById(workOrderId)
                .orElseThrow(() -> new RuntimeException("Work order not found!"));

        job.setStatus(newStatus);
        return workOrderRepository.save(job);
    }
}
