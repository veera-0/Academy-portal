package com.academy.application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.academy.application.entity.Student;

public interface StudentRepository extends JpaRepository<Student,Long>{
	
	Student getStudentByUserName(String userName);
	
    @Query("SELECT s.modules FROM Student s WHERE s.associateId = :studentId")
    
    List<com.academy.application.entity.Module> findEnrolledModules(@Param("studentId") Long studentId);
}
