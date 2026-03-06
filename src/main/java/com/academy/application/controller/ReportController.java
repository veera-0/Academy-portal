package com.academy.application.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.academy.application.entity.Report;
import com.academy.application.service.BatchService;
import com.academy.application.service.ModuleService;
import com.academy.application.service.ReportService;
import com.academy.application.service.StudentService;
import com.academy.application.entity.Module;

@Controller
@RequestMapping("/AcadamyPortal/report")
public class ReportController {

	@Autowired
    private StudentService studentService;
    @Autowired
    private ReportService reportService;
    @Autowired
    private ModuleService moduleService;
    @Autowired
    private BatchService batchService;
 
    @PostMapping("/saveReport")
    public String submitrport(@ModelAttribute("reportObj") Report report, Model model, @RequestParam Long moduleId, @RequestParam Long studentId, @RequestParam Long batchId){
 
        Module module = moduleService.getModuleById(moduleId);
        report.setReportModule(module);
        report.setReportFaculty(module.getFaculty());
        report.setStudent(studentService.getStudentById(studentId));
        report.setReportBatch(batchService.getBatchById(batchId));
        if(reportService.saveReport(report)){
            model.addAttribute("success", true);
            model.addAttribute("reportForm", true);
            return "redirect:/AcademyPortal/student/"+report.getStudent().getAssociateId()+"/reportForm";
        }
        model.addAttribute("error", true);
        return "student";
    }
	
}
