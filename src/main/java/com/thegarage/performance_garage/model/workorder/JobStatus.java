package com.thegarage.performance_garage.model.workorder;

public enum JobStatus {
    IN_QUEUE,
    WRENCHING,          // Currently being worked on
    WAITING_FOR_PARTS,
    COMPLETED
}
