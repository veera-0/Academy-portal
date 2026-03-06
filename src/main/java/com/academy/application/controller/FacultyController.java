package com.academy.application.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
//import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;
import com.academy.application.exception.ControllerException;
import com.academy.application.exception.ServiceException;
import com.academy.application.service.FacultyService;
import com.academy.application.service.ModuleService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/AcademyPortal/faculty")
public class FacultyController {

	@Autowired
    private FacultyService facultyService;
   
    @Autowired
    private ModuleService moduleService;
 
    @GetMapping("/registrationForm")
    public String facultyRegistrationForm(Model model) {
        System.out.println("Form mapping");
        model.addAttribute("facultyRegistration", true);
        model.addAttribute("facultyObj", new Faculty());
        model.addAttribute("availableModules",moduleService.getUnAssignedModules());
        return "admin";
    }
 
    @PostMapping("/register")
    public String facultyRegistration(Model model,@RequestParam List<String> modules, @ModelAttribute("facultyObj") Faculty faculty){
        try {
        	Module module;
            Faculty resultFaculty = facultyService.saveFaculty(faculty);
           
            for(String moduleId: modules){
                Long id = Long.parseLong(moduleId);
                module = moduleService.getModuleById(id);
                module.setFaculty(faculty);
                moduleService.updateModule(module);
            }
     
            model.addAttribute("facultyObj", new Faculty());
            if(resultFaculty != null) {
                model.addAttribute("success", true);
                return "admin";
            }
            model.addAttribute("error", true);
            return "admin";
        }
        catch(ServiceException e) {
        	throw new ControllerException(e.getErrorCode(),e.getErrorMessage());
        }
    }
   
    @GetMapping("/{id}/myModules")
    public String myModules(Model model, @ModelAttribute Faculty faculty,@PathVariable Long id) {
        model.addAttribute("myModules", facultyService.getMyModules(id));
        model.addAttribute("myModulesPath","/AcademyPortal/faculty/"+id+"/myModules" );
        model.addAttribute("facultyObj", faculty);
        return "faculty";
    }
   
    @GetMapping("{id}/reports")
    public String reports(Model model, @PathVariable Long id){
        model.addAttribute("reports", facultyService.getFacultyById(id).getReports());
        model.addAttribute("myModulesPath","/AcademyPortal/faculty/"+id+"/myModules" );
        return "faculty";
    }

}
