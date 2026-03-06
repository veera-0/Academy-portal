package com.academy.application.service.serviceImpl;

import org.springframework.stereotype.Service;

import com.academy.application.entity.Admin;
import com.academy.application.entity.Faculty;
import com.academy.application.exception.ServiceException;
import com.academy.application.repository.AdminRepository;
import com.academy.application.service.AdminService;
import com.academy.application.service.FacultyService;

@Service
public class AdminServiceImpl implements AdminService{

	private AdminRepository adminRepo;
	private FacultyService facultyService;
//	private ModuleService moduleService;
	public AdminServiceImpl(AdminRepository adminRepo) {
		super();
		this.adminRepo = adminRepo;
	}
	@Override
	public Admin authenticateAdmin(String userName, String password) {
//		try {
//			Admin admin = adminRepo.getReferenceById(1);
//			if(admin!=null && admin.getUserName().equals(userName) && admin.getPassword().equals(password)) {
//				return admin;
//			}
//			else {
//				throw new ServiceException("722","Admin not found");
//			}
//		}
//		catch(Exception e) {
//			throw new ServiceException("701","Something wrong"+e.getMessage());
//		}
		Admin admin = adminRepo.getReferenceById(1);
		if(admin!=null && admin.getUserName().equals(userName) && admin.getPassword().equals(password)) {
			return admin;
		}
		
		return null;
	}
	
	
	@Override
	public String facultyRegistration(Faculty faculty) {
		if(faculty.getUserName() == null) {
			throw new ServiceException("701","Faculty cannot be saved.");
		}
		facultyService.saveFaculty(faculty);
		return null;
	}
//	@Override
//	public String moduleRegistration(Module module) {
//		moduleService.saveModule();
//		return null;
//	}
//	
//	@Override
//	public String allocateBatch(Module module) {
//		return null;
//	}

}
