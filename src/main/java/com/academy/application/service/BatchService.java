package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.Batch;

public interface BatchService {
	Batch createBatch(Batch batch);
	 
    List<Batch> batchList();
 
    Batch getBatchById(Long id);
 
    Batch updateBatch(Long id, Batch batch);
 
    void deleteBatch(Long id);
}
