package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.BatchAllocation;


 
public interface BatchAllocationService {
    List<BatchAllocation> getPendingEnrollments();
    boolean Allocate(BatchAllocation enrollment);
}
