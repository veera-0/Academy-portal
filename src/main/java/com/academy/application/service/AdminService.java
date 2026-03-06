package com.academy.application.service;

import com.academy.application.entity.Admin;
import com.academy.application.entity.Faculty;

public interface AdminService {
	Admin authenticateAdmin(String userName, String Password);
	String facultyRegistration(Faculty faculty);
//	String allocateBatch(Module module);
//	String moduleRegistration(Module module);
}
