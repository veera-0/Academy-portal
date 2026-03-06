package com.academy.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.Module;

public interface ModuleRepository extends JpaRepository<Module, Long>{
	public Module findByModuleName(String name);
}
