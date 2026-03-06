package com.academy.application.entity;

import jakarta.persistence.*;

@Entity
public class Batch {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long batchId;
    private String batchName;
    
    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;
    public Batch() {}
    
    public Batch(String batchName, Module module) {
		super();
		this.batchName = batchName;
		this.module = module;
	}
    
    
	public Long getBatchId() {
		return batchId;
	}
	public void setBatchId(Long batchId) {
		this.batchId = batchId;
	}
	public String getBatchName() {
		return batchName;
	}
	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}
	public Module getModule() {
		return module;
	}
	public void setModule(Module module) {
		this.module = module;
	}
	
    
}
