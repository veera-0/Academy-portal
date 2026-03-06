package com.academy.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.Report;

public interface ReportRepository extends JpaRepository<Report,Long>{
	
}
