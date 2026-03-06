package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;

public interface FacultyService {
	
	public Faculty saveFaculty(Faculty faculty);
	
	public Faculty getFacultyById(Long id);
	
	public void deleteFacultyById(Long id);
	
	public Faculty updateFaculty(Faculty faculty);
	
	public Faculty authenticateFaculty(String email,String password);
	
	public List<Faculty> getAllFaculties();
 
    public List<Module> getMyModules(Long facultyId);
}
