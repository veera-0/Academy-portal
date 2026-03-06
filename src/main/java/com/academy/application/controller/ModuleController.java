package com.academy.application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.academy.application.entity.Module;
import com.academy.application.service.ModuleService;

@Controller
@RequestMapping("AcademyPortal/module")
public class ModuleController {
	
	@Autowired
    private ModuleService moduleService;
 
 
    @GetMapping("/registrationForm")
    public String addModuleForm(Model model) {
        model.addAttribute("moduleRegistration", true);
        model.addAttribute("module", new Module());
        return "admin";
    }
 
    @PostMapping("/register")
    public String saveModule(Model model, @ModelAttribute Module module) {
        Module resultModule = moduleService.saveModule(module);
        model.addAttribute("module", new Module());
        if (resultModule != null) {
            model.addAttribute("success",true);
            return "admin";
        }
        model.addAttribute("error", true);
        return "admin";
    }
 
    @GetMapping("/edit/{moduleId}")
    public String editModuleForm(@PathVariable Long moduleId, Model model) {
        Module module = moduleService.getModuleById(moduleId);
        model.addAttribute("module", module);
        return "editModule";
    }
    @PostMapping("/edit/updateModule")
    public String updateModule(@ModelAttribute Module module) {
        moduleService.updateModule(module);
        return "redirect:/modules/list";
    }
 
 
    @GetMapping("/delete/{moduleId}")
    public String deleteModule(@PathVariable Long moduleId) {
        moduleService.deleteModule(moduleId);
        return "redirect:/modules/list";
    }
}
