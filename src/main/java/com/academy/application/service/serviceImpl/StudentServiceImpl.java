package com.academy.application.service.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.academy.application.entity.Module;
import com.academy.application.entity.Student;
import com.academy.application.exception.ServiceException;
import com.academy.application.repository.StudentRepository;
import com.academy.application.service.ModuleService;
import com.academy.application.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	private StudentRepository studentRepository;
    @Autowired
    private ModuleService moduleService;
   
    public StudentServiceImpl(StudentRepository studentRepo) {
        super();
        this.studentRepository = studentRepo;
    }
   
    @Override
    public Student authenticateStudent(String userName, String password) {
    	try {
    		Student student = studentRepository.getStudentByUserName(userName);
    		if(student != null) {
    			if( student.getPassword()!=null && student.getPassword().equals(password)) {
    				return student;
    			}
    			else {
    				throw new ServiceException("709","Unautherized access");
    			}
    		}else {
    			throw new ServiceException("709","Unauthorized acces");
    		}
    	}
    	catch(Exception e) {
    		throw new ServiceException("710","Something wrong during student validation");
    	}
    }
 
    @Override
    public List<Module> getEnrolledModules(Long associatedId) {
        return studentRepository.findEnrolledModules(associatedId);
    }
   
    @Override
    public Boolean enrollModule(Long studentId, Long moduleId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Module module = moduleService.getModuleById(moduleId);
        if(student!=null && module!=null){
            student.getModules().add(module);
            module.getStudents().add(student);
            studentRepository.save(student);
            moduleService.updateModule(module);
            return true;
        }
        return false;
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
        
    	
    }
 
    public Student createStudent(Student student) {
        return (Student) studentRepository.save(student);
    }
 
    public Student getStudentById(Long associateId) {
        return (Student) studentRepository.findById(associateId).orElse(null);
    }
 
    public Student updateStudent(Student student) {    
        return (Student) studentRepository.save(student);
    }
 
    public void deleteStudent(Long associateId) {
        studentRepository.deleteById(associateId);
    }
}
