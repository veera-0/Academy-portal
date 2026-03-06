package com.academy.application.service;

import java.util.List;

import com.academy.application.entity.Report;

public interface ReportService {
	
	boolean saveReport(Report report);
    List<Report> getAllReports();
}
