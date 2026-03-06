package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.Module;
import com.academy.application.entity.Student;

public interface StudentService {
	
	public Student authenticateStudent(String userName, String password);
    public List<Student> getAllStudents();
 
    public Student createStudent(Student student);
 
    public Student getStudentById(Long associateId);
 
    public Student updateStudent(Student student);
 
    public void deleteStudent(Long associateId);
 
    public List<Module> getEnrolledModules(Long associatedId);
    public Boolean enrollModule(Long studentId, Long moduleId);
}
