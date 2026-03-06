package com.academy.application.service.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;
import com.academy.application.exception.ServiceException;
import com.academy.application.repository.FacultyRepository;
import com.academy.application.service.FacultyService;

@Service
public class FacultyServiceImpl implements FacultyService{
	
	private FacultyRepository facultyRepo;
	

	public FacultyServiceImpl(FacultyRepository facultyRepo) {
		super();
		this.facultyRepo = facultyRepo;
	}

	@Override
	public Faculty saveFaculty(Faculty faculty) {
//		try {
//			if(faculty.getUserName().isEmpty() || faculty.getUserName().length()<= 5) {
//				throw new ServiceException("702","Faculty cannot be saved , as its empty");
//			}
			return facultyRepo.save(faculty);
//		}
//		catch(IllegalArgumentException e) {
//			throw new ServiceException("704","Given faculty is null"+e.getMessage());
//		}
//		catch(Exception e) {
//			throw new ServiceException("703","Someting internal error");
//		}
//		return 
	}

	@Override
	public Faculty getFacultyById(Long id) {
//		try {
			Optional<Faculty> facu = facultyRepo.findById(id);
			return facu.get();
//		}catch(IllegalArgumentException e) {
//			throw new ServiceException("706","Given id is null , ");
//		}
//		catch(NoSuchElementException e) {
//			throw new ServiceException("707","Given faculty id doesnot exist"+e.getMessage());
//		}
	}

	@Override
	public void deleteFacultyById(Long id) {
//		try {
			facultyRepo.deleteById(id);
//		}
//		catch(NoSuchElementException e) {
//			throw new ServiceException("707","Given faculty id doesnot exist"+e.getMessage());
//		}
		
	}

	@Override
	public Faculty updateFaculty(Faculty faculty) {
		return facultyRepo.save(faculty);
	}

	@Override
	public Faculty authenticateFaculty(String userName, String password) {

		Faculty faculty = facultyRepo.findFacultyByUserName(userName);
		if(faculty!=null && faculty.getPassword().equals(password)) {
			return faculty;
		}
		
		return null;
	}

	
	
	public List<Faculty> getAllFaculties(){
		try {
			List<Faculty> facList = facultyRepo.findAll();
			if(facList.isEmpty()) {
				throw new ServiceException("705","Nothing to display as it is empty");
			}
			return facList;
		}
		catch(Exception e) {
			throw new ServiceException("701","Something went wrong");
		}
	}
	
//	public List<Module> getMyModules(Long facultyId);
	@Override
	public List<Module> getMyModules(Long facultyId) {
		return ((Faculty)facultyRepo.findById(facultyId).get()).getModules();
	}

}
