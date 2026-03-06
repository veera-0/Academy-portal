package com.academy.application.entity;

import java.util.List;
import java.util.Set;

import jakarta.persistence.*;


@Entity
@Table(name="student")
public class Student {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long associateId;
    private String userName;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String contactNumber;
    private String emailId;
    private String password;
   
    @OneToMany(mappedBy = "student")
    private List<Report> reports;
 
    public List<Report> getReports() {
        return reports;
    }
 
    public void setReports(List<Report> reports) {
        this.reports = reports;
    }
 
    @ManyToMany
    @JoinTable(name = "enrollments",
                joinColumns = @JoinColumn(name = "associate_Id"),
                inverseJoinColumns = @JoinColumn(name = "module_Id"))
    private Set<Module> modules;
 
    public Student() {
       
    }
 
 
    public Student(Long associateId, String userName, String firstName, String lastName, int age, String gender,
            String contactNumber, String emailId, String password, List<Report> reports, Set<Module> modules) {
        this.associateId = associateId;
        this.userName = userName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.emailId = emailId;
        this.password = password;
        this.reports = reports;
        this.modules = modules;
    }
 
    public String getUserName() {
        return userName;
    }
 
    public void setUserName(String userName) {
        this.userName = userName;
    }
 
    public Long getAssociateId() {
        return associateId;
    }
 
    public void setAssociateId(Long associateId) {
        this.associateId = associateId;
    }
 
    public String getFirstName() {
        return firstName;
    }
 
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
 
    public String getLastName() {  
        return lastName;
    }
 
    public String getName(){
        return firstName+" "+lastName;
    }
 
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
 
    public int getAge() {
        return age;
    }
 
    public void setAge(int age) {
        this.age = age;
    }
 
    public String getGender() {
        return gender;
    }
 
    public void setGender(String gender) {
        this.gender = gender;
    }
 
    public String getContactNumber() {
        return contactNumber;
    }
 
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }
 
    public String getEmailId() {
        return emailId;
    }
 
    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }
 
    public String getPassword() {
        return password;
    }
 
    public void setPassword(String password) {
        this.password = password;
    }
 
    public Set<Module> getModules() {
        return modules;
    }
 
    public void setModules(Set<Module> modules) {
        this.modules = modules;
    }
    
}
