package com.academy.application.entity;


public class PendingRequest {
	private Long requestId;
    private Student student;
    private Module module;
    private Batch batch;
 
    public PendingRequest(Long requestId, Student student, Module module, Batch batch) {
        this.requestId = requestId;
        this.student = student;
        this.module = module;
        this.batch = batch;
    }
    public PendingRequest() {  }
 
    public Long getRequestId() {
        return requestId;
    }
    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public Module getModule() {
        return module;
    }
    public void setModule(Module module) {
        this.module = module;
    }
    public Batch getBatch() {
        return batch;
    }
    public void setBatch(Batch batch) {
        this.batch = batch;
    }
}
