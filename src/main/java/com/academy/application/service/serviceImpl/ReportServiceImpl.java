package com.academy.application.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.academy.application.entity.Report;
import com.academy.application.repository.ReportRepository;
import com.academy.application.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService{
	
	@Autowired
    private ReportRepository reportRepository;
 
    public ReportServiceImpl(ReportRepository reportRepository){
        this.reportRepository = reportRepository;
    }
    @Override
    public boolean saveReport(Report report) {
        if(reportRepository.save(report)!= null)
            return true;
        return false;
    }
    @Override
    public List<Report> getAllReports() {
        reportRepository.findAll();
        return null;
    }
}
