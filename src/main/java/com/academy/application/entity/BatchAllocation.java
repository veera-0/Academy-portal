package com.academy.application.entity;

import jakarta.persistence.*;

@Entity
public class BatchAllocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentId;
 
    private Long moduleId;
    private Long studentId;
 
    @ManyToOne
    @JoinColumn(name = "batch_id")
    private Batch batch;
 
    public BatchAllocation() {
    }
 
    public BatchAllocation(Long moduleId, Long studentId) {
        this.moduleId = moduleId;
        this.studentId = studentId;
    }
 
    public Long getModuleId() {
        return moduleId;
    }
 
    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }
 
    public Long getStudentId() {
        return studentId;
    }
 
    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
 
    public Long getEnrollmentId() {
        return enrollmentId;
    }
 
    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
 
    public Batch getBatch() {
        return batch;
    }
 
    public void setBatch(Batch batch) {
        this.batch = batch;
    }
 
}
