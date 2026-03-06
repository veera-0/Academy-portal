package com.academy.application.entity;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
public class Faculty {

	@Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long facultyId;
   
    private String userName;
    private String fullName;
   
    @Column(unique=true)
    private String email;
   
    private char gender;
   
    private String contactNum;
   
    private String password;
   
    // yyyy-MM-dd-HH-mm-ss format
    private LocalDate dateOfJoin;
   
    @OneToMany(mappedBy = "faculty")
    private List<Module> modules;
   
    @OneToMany(mappedBy = "reportFaculty")
    private List<Report> reports;
 
    public Faculty() {}
 
    public Faculty(Long facultyId, String userName, String fullName, String email, char gender, String contactNum,
            String password, LocalDate dateOfJoin, List<Module> modules) {
        this.facultyId = facultyId;
        this.userName = userName;
        this.fullName = fullName;
        this.email = email;
        this.gender = gender;
        this.contactNum = contactNum;
        this.password = password;
        this.dateOfJoin = dateOfJoin;
        this.modules = modules;
    }
 
    public Long getFacultyId() {
        return facultyId;
    }
 
    public void setFacultyId(Long facultyId) {
        this.facultyId = facultyId;
    }
 
    public String getFullName() {
        return fullName;
    }
 
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
 
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    public char getGender() {
        return gender;
    }
 
    public void setGender(char gender) {
        this.gender = gender;
    }
 
    public String getContactNum() {
        return contactNum;
    }
 
    public void setContactNum(String contactNum) {
        this.contactNum = contactNum;
    }
 
    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }
 
    public LocalDate getDateOfJoin() {
        return dateOfJoin;
    }
 
    public void setDateOfJoin(LocalDate dateOfJoin) {
        this.dateOfJoin = dateOfJoin;
    }
 
    public List<Module> getModules() {
        return modules;
    }
 
    public void setModules(List<Module> modules) {
        this.modules = modules;
    }
 
    public String getUserName() {
        return userName;
    }
 
    public void setUserName(String userName) {
        this.userName = userName;
    }

	public List<Report> getReports() {
		return reports;
	}

	public void setReports(List<Report> reports) {
		this.reports = reports;
	}
    
    
	
	
}
