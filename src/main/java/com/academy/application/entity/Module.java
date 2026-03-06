package com.academy.application.entity;

import java.util.List;
import java.util.Set;
 
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
 
@Entity
public class Module {
 
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long moduleId;
    private String moduleName;
    private String moduleDuration;
    private String moduleDescription;
 
    @OneToMany(mappedBy = "module")
    private List<Batch> batches;
   
    @ManyToMany(mappedBy = "modules")
    private Set<Student> students;
 
    @ManyToOne
    @JoinColumn(name="faculty_id")
    private Faculty faculty;
   
    @OneToMany(mappedBy = "reportModule")
    private List<Report> reports;
 
    public Module() {}
   
    public Module(Long moduleId, String moduleName, String moduleDuration, String moduleDescription,
            List<Batch> batches, Set<Student> students, Faculty faculty) {
        this.moduleId = moduleId;
        this.moduleName = moduleName;
        this.moduleDuration = moduleDuration;
        this.moduleDescription = moduleDescription;
        this.batches = batches;
        this.students = students;
        this.faculty = faculty;
    }
 
    public Faculty getFaculty() {
        return faculty;
    }
    public void setFaculty(Faculty faculty) {
        this.faculty = faculty;
    }
    public Long getModuleId() {
        return moduleId;
    }
    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }
    public String getModuleName() {
        return moduleName;
    }
    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
    public String getModuleDuration() {
        return moduleDuration;
    }
    public void setModuleDuration(String moduleDuration) {
        this.moduleDuration = moduleDuration;
    }
    public String getModuleDescription() {
        return moduleDescription;
    }
    public void setModuleDescription(String moduleDescription) {
        this.moduleDescription = moduleDescription;
    }
    public List<Batch> getBatches() {
        return batches;
    }
    public void setBatches(List<Batch> batches) {
        this.batches = batches;
    }
 
    public Set<Student> getStudents() {
        return students;
    }
 
    public void setStudents(Set<Student> students) {
        this.students = students;
    }
 
    public List<Report> getReports() {
        return reports;
    }
 
    public void setReports(List<Report> reports) {
        this.reports = reports;
    }
   
}