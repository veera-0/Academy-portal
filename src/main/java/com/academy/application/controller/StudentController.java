package com.academy.application.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.academy.application.entity.Module;
import com.academy.application.entity.Report;
import com.academy.application.entity.Student;
import com.academy.application.service.BatchService;
import com.academy.application.service.ModuleService;
import com.academy.application.service.ReportService;
import com.academy.application.service.StudentService;

import jakarta.servlet.http.HttpServletRequest;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("AcademyPortal/student")
public class StudentController {

	@Autowired
    private StudentService studentService;
    @Autowired
    private ModuleService moduleService;
    @Autowired
    private BatchService batchService;
    @Autowired
    private ReportService reportService;
 
    @GetMapping("/registrationForm")
    public String registrationForm(Model model){
        model.addAttribute("studentObj", new Student());
        return "studentRegistration";
    }
 
    @PostMapping("/register")
    public String registerStudent(HttpServletRequest request, @ModelAttribute Student student, Model model) {
        Student resultStudent = studentService.createStudent(student);
        if(resultStudent != null){
            model.addAttribute("success", true);
            return "redirect:../login";
        }
        model.addAttribute("error", true);
        return "./registrationForm";
    }
 
    @GetMapping("/{id}/enrolledModules")
    public String enrolledModules(Model model, @PathVariable Long id){
        model.addAttribute("enrolledPath", "/AcademyPortal/student/"+id+"/enrolledModules");
        model.addAttribute("modulePath", "/AcademyPortal/student/"+id+"/modules");
        model.addAttribute("reportPath", "/AcademyPortal/student/"+id+"/reports");
        model.addAttribute("enrolledModules", studentService.getEnrolledModules(id));
        return "student";
    }
 
    @GetMapping("/{id}/modules")
    public String allModules(Model model, @PathVariable Long id){
        model.addAttribute("enrolledPath", "/AcademyPortal/student/"+id+"/enrolledModules");
        model.addAttribute("modulePath", "/AcademyPortal/student/"+id+"/modules");
        model.addAttribute("reportPath", "/AcademyPortal/student/"+id+"/reports");
        List<Module> modules =  moduleService.getAllModules();
        modules.removeAll(studentService.getEnrolledModules(id));
        model.addAttribute("modules", modules);
        return "student";
    }
 
    @GetMapping("/{studentId}/{moduleId}/enroll")
    public String getMethodName(Model model, @PathVariable Long studentId, @PathVariable Long moduleId) {
        model.addAttribute("erolledPath", "/AcademyPortal/student/"+studentId+"/enrolledModules");
        model.addAttribute("modulePath", "/AcademyPortal/student/"+studentId+"/modules");
        model.addAttribute("reportPath", "/AcademyPortal/student/"+studentId+"/reports");
        if(studentService.enrollModule(studentId, moduleId)){
            model.addAttribute("enrolledModules", studentService.getEnrolledModules(studentId));
            return "student";
        }
        List<Module> modules =  moduleService.getAllModules();
        modules.removeAll(studentService.getEnrolledModules(studentId));
        model.addAttribute("modules", modules);
        return "student";
    }
   
    @GetMapping("/{studentId}/reports/reportForm")
    public String getreportForm(Model model, @PathVariable Long studentId) {
        model.addAttribute("erolledPath", "/AcademyPortal/student/"+studentId+"/enrolledModules");
        model.addAttribute("modulePath", "/AcademyPortal/student/"+studentId+"/modules");
        model.addAttribute("reportPath", "/AcademyPortal/student/"+studentId+"/reports");
        model.addAttribute("reportForm", true);
        model.addAttribute("reportObj", new Report());
        model.addAttribute("batches", batchService.batchList());
        model.addAttribute("student", studentService.getStudentById(studentId));
        return "student";
    }
   
    @GetMapping("/{id}/reports")
    public String reports(Model model, @PathVariable Long id){
        model.addAttribute("enrolledPath", "/AcademyPortal/student/"+id+"/enrolledModules");
        model.addAttribute("modulePath", "/AcademyPortal/student/"+id+"/modules");
        model.addAttribute("reportPath", "/AcademyPortal/student/"+id+"/reports");
        model.addAttribute("reports", studentService.getStudentById(id).getReports());
        return "student";
    }
	
}
