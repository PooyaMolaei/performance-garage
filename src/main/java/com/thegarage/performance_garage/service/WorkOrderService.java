package com.thegarage.performance_garage.service;

import com.thegarage.performance_garage.model.JobStatus;
import com.thegarage.performance_garage.model.WorkOrder;
import org.springframework.stereotype.Service;

@Service
public interface WorkOrderService {
    WorkOrder createJob(Long carId, String description);
    WorkOrder updateJobStatus(Long workOrderId, JobStatus newStatus);
}
