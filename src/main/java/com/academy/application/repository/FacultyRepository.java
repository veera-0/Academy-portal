package com.academy.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.Faculty;

public interface FacultyRepository extends JpaRepository<Faculty,Long>{

	public Faculty findFacultyByEmail(String email);
	public Faculty findFacultyByUserName(String email);
	
}
