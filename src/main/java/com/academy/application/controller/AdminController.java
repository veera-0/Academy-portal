package com.academy.application.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.academy.application.entity.Admin;
import com.academy.application.entity.Batch;
import com.academy.application.entity.BatchAllocation;
import com.academy.application.entity.Faculty;
import com.academy.application.entity.Module;
import com.academy.application.entity.PendingRequest;
import com.academy.application.entity.Student;
import com.academy.application.exception.ControllerException;
import com.academy.application.exception.ServiceException;
import com.academy.application.service.AdminService;
import com.academy.application.service.BatchAllocationService;
import com.academy.application.service.BatchAllocationService;
import com.academy.application.service.BatchService;
import com.academy.application.service.FacultyService;
import com.academy.application.service.ModuleService;
import com.academy.application.service.ReportService;
import com.academy.application.service.StudentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/AcademyPortal")
public class AdminController {
	
	@Autowired
    private AdminService adminService;
    @Autowired
    private FacultyService facultyService;
    @Autowired
    private ModuleService moduleService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private BatchService batchService;
    @Autowired
    private BatchAllocationService batchAllocationService;
    @Autowired
    private ReportService reportService;
 
    @GetMapping("/")
    public String base(Model model) {
        model.addAttribute("var", "hello");
        return "home";
    }
   
    @PostMapping("/authenticate")
    public String autheticateUser(HttpServletRequest request, Model model){
        
//    	String userName = request.getParameter("userName");
//        String password = request.getParameter("password");
//        Admin admin;
//        Faculty faculty;
//        Student student;
//        
//    	if((admin = adminService.authenticateAdmin(userName, password))!= null) {
//            return "redirect:./admin/module";
//        }
//        else if((faculty = facultyService.authenticateFaculty(userName, password))!=null) {
//            return "redirect:./faculty/"+faculty.getFacultyId()+"/myModules";
//        }
//        else if((student = studentService.authenticateStudent(userName,password))!=null){
//            return "redirect:./student/"+student.getAssociateId()+"/enrolledModules";
//        }
////    	throw new ServiceException("801","No one is there");
//    	return "redirect:./login";
    	try {
    		String userName = request.getParameter("userName");
            String password = request.getParameter("password");
            Admin admin;
            Faculty faculty;
            Student student;
            
        	if((admin = adminService.authenticateAdmin(userName, password))!= null) {
                return "redirect:./admin/module";
            }
            else if((faculty = facultyService.authenticateFaculty(userName, password))!=null) {
                return "redirect:./faculty/"+faculty.getFacultyId()+"/myModules";
            }
            else if((student = studentService.authenticateStudent(userName,password))!=null){
                return "redirect:./student/"+student.getAssociateId()+"/enrolledModules";
            }
//        	throw new ServiceException("801","No one is there");
        	return "redirect:./login";
        }
    	catch(ServiceException e) {
    		throw new ControllerException(e.getErrorCode(),e.getErrorMessage());
    	}
    }
 
    @GetMapping("/admin/module")
    public String admin(Model model) {
        List<Module> modules = moduleService.getAllModules();
        model.addAttribute("modules", modules);
        return "admin";
    }
   
    @GetMapping("/admin/{moduleId}")
    public String getBatches(Model model, @PathVariable Long moduleId) {
        model.addAttribute("success", true);
        Module module = moduleService.getModuleById(moduleId);
        model.addAttribute("batches", module.getBatches());
        return "admin";
    }
   
    @GetMapping("/admin/{moduleId}/batchRegistrationForm")
    public String addBatch(Model model, @PathVariable Long moduleId) {
        model.addAttribute("batchRegistration", true);
        model.addAttribute("moduleId", moduleId);
        model.addAttribute("batchObj", new Batch());
        return "admin";
    }
   
    @PostMapping("/admin/{moduleId}/registerBatch")
    public String registerBatch(Model model, @ModelAttribute("batchObj") Batch batch, @PathVariable Long moduleId) {
        Module module = moduleService.getModuleById(moduleId);
        if(module != null){
            batch.setModule(module);
            module.getBatches().add(batch);
            batchService.createBatch(batch);
//            module.setModuleName(module.getModuleName());
            moduleService.saveModule(module);
            return "redirect:../"+moduleId;
        }
        return "admin";
    }
 
    @GetMapping("/admin/faculty")
    public String facultyList(Model model){
        List<Faculty> faculties = facultyService.getAllFaculties();
//        if(faculties.isEmpty()) {
//        	throw new CustomException();
//        }
        model.addAttribute("faculties", faculties);
        return "admin";
    }
 
    @GetMapping("/admin/requests")
    public String getRequests(Model model){
        model.addAttribute("pendingRequests", getPendingRequests());
        model.addAttribute("allocateObj", new BatchAllocation());
        return "admin";
    }
 
    @PostMapping("/admin/allocateBatch")
    public String allocateBatch(Model model, @ModelAttribute BatchAllocation allocateObj, @RequestParam Long requestId, @RequestParam Long moduleId, @RequestParam Long studentId) {
        allocateObj.setEnrollmentId(requestId);
        allocateObj.setModuleId(moduleId);
        allocateObj.setStudentId(studentId);
        System.out.println(allocateObj.getEnrollmentId()+" "+ allocateObj.getModuleId() +" "+ allocateObj.getStudentId() +" "+ allocateObj.getBatch());
        if(batchAllocationService.Allocate(allocateObj)){
            model.addAttribute("pendingRequests", getPendingRequests());
            model.addAttribute("success", "true");
            return "admin";
        }
        model.addAttribute("pendingRequests", getPendingRequests());
        model.addAttribute("error",true);
        return "admin";
    }
 
 
    public List<PendingRequest> getPendingRequests(){
        List<PendingRequest> pendingRequests = new ArrayList<>();
        for(BatchAllocation allocation : batchAllocationService.getPendingEnrollments()){
            Student student = studentService.getStudentById(allocation.getStudentId());
            Module module = moduleService.getModuleById(allocation.getModuleId());
            pendingRequests.add(new PendingRequest(allocation.getEnrollmentId(), student, module, allocation.getBatch()));
        }
        for(PendingRequest request : pendingRequests)
            System.out.println(request.getRequestId() + " "+ request.getModule().getModuleId());
        return pendingRequests;
    }
   
    @GetMapping("/reports")
    public String reports(Model model){
        model.addAttribute("reports", reportService.getAllReports());
        return "admin";
    }
   
    @GetMapping("/login")
    public String login() {
        return "login";
    }
   
	
}	
