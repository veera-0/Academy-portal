package com.academy.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.BatchAllocation;

 
public interface BatchAllocationRepository extends JpaRepository<BatchAllocation, Long>{
   
}
