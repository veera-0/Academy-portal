package com.academy.application.entity;

import jakarta.persistence.*;

@Entity
@Table
public class Report {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long reportId;
 
    private Long rating;
   
    @ManyToOne
    @JoinColumn(name="student_id")
    private Student student;
 
    @ManyToOne
    @JoinColumn(name = "faculty_id")
    private Faculty reportFaculty;
 
    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module reportModule;
 
    @ManyToOne
    @JoinColumn(name = "batch_id")
    private Batch reportBatch;
 
    public Report() {
    }
 
    public Report(Long reportId, Long rating, Student student, Faculty reportFaculty, Module reportModule,
            Batch reportBatch) {
        this.reportId = reportId;
        this.rating = rating;
        this.student = student;
        this.reportFaculty = reportFaculty;
        this.reportModule = reportModule;
        this.reportBatch = reportBatch;
    }
 
    public Long getReportId() {
        return reportId;
    }
 
    public void setReportId(Long reportId) {
        this.reportId = reportId;
    }
 
    public Long getRating() {
        return rating;
    }
 
    public void setRating(Long rating) {
        this.rating = rating;
    }
 
    public Student getStudent() {
        return student;
    }
 
    public void setStudent(Student student) {
        this.student = student;
    }
 
    public Faculty getReportFaculty() {
        return reportFaculty;
    }
 
    public void setReportFaculty(Faculty reportFaculty) {
        this.reportFaculty = reportFaculty;
    }
 
    public Module getReportModule() {
        return reportModule;
    }
 
    public void setReportModule(Module reportModule) {
        this.reportModule = reportModule;
    }
 
    public Batch getReportBatch() {
        return reportBatch;
    }
 
    public void setReportBatch(Batch reportBatch) {
        this.reportBatch = reportBatch;
    }
   
}
