package com.academy.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin,Integer>{

}
