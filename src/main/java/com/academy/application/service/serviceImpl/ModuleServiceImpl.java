package com.academy.application.service.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;
import com.academy.application.repository.ModuleRepository;
import com.academy.application.service.ModuleService;

@Service
public class ModuleServiceImpl implements ModuleService{
	
	@Autowired
    private ModuleRepository moduleRepository;
 
    @Override
    public List<Module> getAllModules() {
        return moduleRepository.findAll();
    }
 
    @Override
    public Module getModuleById(Long moduleId) {
        Optional<Module> optionalModule = moduleRepository.findById(moduleId);
        return optionalModule.orElse(null);
    }
 
    @Override
    public Module saveModule(Module module) {
        return moduleRepository.save(module);
    }
 
    @Override
    public void deleteModule(Long moduleId) {
        moduleRepository.deleteById(moduleId);
    }    
   
    @Override
    public void updateModule(Module module) {
        moduleRepository.save(module);
    }
 
    @Override
    public List<Module> getUnAssignedModules() {
        List<Module> modules = moduleRepository.findAll();
        List<Module> unAssingedModules = new ArrayList<>();
        for( Module module : modules){
            if(module.getFaculty()==null){
                unAssingedModules.add(module);
            }
        }
        return unAssingedModules;
    }
 
    @Override
    public Module getModuleByModuleName(String moduleName) {
        return moduleRepository.findByModuleName(moduleName);
    }
   


}
