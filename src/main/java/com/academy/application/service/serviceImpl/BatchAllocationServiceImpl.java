package com.academy.application.service.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.academy.application.entity.BatchAllocation;
import com.academy.application.repository.BatchAllocationRepository;
import com.academy.application.service.BatchAllocationService;

@Service
public class BatchAllocationServiceImpl implements BatchAllocationService{
 
    private BatchAllocationRepository batchAllocationRepository;
 
    public BatchAllocationServiceImpl(BatchAllocationRepository batchAllocationRepository){
        this.batchAllocationRepository = batchAllocationRepository;
    }
 
    @Override
    public List<BatchAllocation> getPendingEnrollments() {
        List<BatchAllocation> enrollments = batchAllocationRepository.findAll();
 
        List<BatchAllocation> pendingEnrollments = new ArrayList<>();
        for(BatchAllocation enrollment : enrollments){
            if(enrollment.getBatch()== null)
                pendingEnrollments.add(enrollment);
        }
        return pendingEnrollments;
    }
 
    @Override
    public boolean Allocate(BatchAllocation enrollment) {
        if((batchAllocationRepository.save(enrollment))!=null)
            return true;
        return false;
    }
   
}
