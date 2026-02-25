package com.thegarage.performance_garage.controller;

import com.thegarage.performance_garage.model.JobStatus;
import com.thegarage.performance_garage.model.WorkOrder;
import com.thegarage.performance_garage.service.WorkOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/work-orders")
public class WorkOrderController {
    private final WorkOrderService workOrderService;

    // same comment from car controller
    public WorkOrderController(WorkOrderService workOrderService) {
        this.workOrderService = workOrderService;
    }

    @PostMapping("/car/{carId}")
    @ResponseStatus(HttpStatus.CREATED)
    public WorkOrder openTicket(@PathVariable("carId") Long carId, @RequestBody String description) {
        return workOrderService.createJob(carId, description);
    }

    @PatchMapping("/{workOrderId}/status")
    public WorkOrder changeStatus(@PathVariable Long workOrderId, @RequestParam JobStatus newStatus) {
        return workOrderService.updateJobStatus(workOrderId, newStatus);
    }


}
