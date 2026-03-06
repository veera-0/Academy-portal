package com.academy.application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.academy.application.entity.Batch;
import com.academy.application.entity.Faculty;
import com.academy.application.service.BatchService;

@Controller
@RequestMapping("AcademyPortal/batch")
public class BatchController {

	
	@Autowired
    private BatchService batchService;

    @GetMapping("/registrationForm")
    public String batchRegistrationForm(Model model) {
        model.addAttribute("batchRegistrationForm", true);
        return "admin";
    }
 
    @GetMapping("/register")
    public String registerBatch(Model model, @ModelAttribute Batch batch){
        Batch resultBatch = batchService.createBatch(batch);
        model.addAttribute("facultyObj", new Faculty());
		if(resultBatch != null) {
            model.addAttribute("success", true);
			return "admin";
		}
        model.addAttribute("error", true);
		return "admin";
    }
 
    @GetMapping("/list")
    public String batchList(Model model) {
        List<Batch> batches = batchService.batchList();
        model.addAttribute("batches", batches);
        return "batchList";
    }
}
