package com.academy.application.service.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.academy.application.entity.Batch;
import com.academy.application.repository.BatchRepository;
import com.academy.application.service.BatchService;

@Service
public class BatchServiceImpl implements BatchService{
	
	private BatchRepository batchRepository;
    @Override
    public List<Batch> batchList(){
    	return batchRepository.findAll();
    }
    @Override
    public Batch getBatchById(Long id) {
        return batchRepository.findById(id).orElse(null);
    }
 
    @Override
    public Batch updateBatch(Long id, Batch batch) {
        Batch existingBatch = batchRepository.findById(id).orElse(null);
 
        existingBatch.setBatchName(batch.getBatchName());
        existingBatch.setModule(batch.getModule());
 
        return batchRepository.save(existingBatch);
    }
 
    @Override
    public void deleteBatch(Long id) {
        Batch existingBatch = batchRepository.findById(id).orElse(null);
        batchRepository.delete(existingBatch);
    }
 
	@Override
	public Batch createBatch(Batch batch) {
		batchRepository.save(batch);
		return null;
	}
}
