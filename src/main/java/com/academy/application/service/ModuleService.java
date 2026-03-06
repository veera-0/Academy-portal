package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;

public interface ModuleService {
	
	List<Module> getAllModules();
    Module getModuleById(Long moduleId);
    Module saveModule(Module module);
    void deleteModule(Long moduleId);
    void updateModule(Module module);
    List<Module> getUnAssignedModules();
 
    Module getModuleByModuleName(String moduleName);
}
