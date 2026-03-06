package com.academy.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.application.entity.Batch;

public interface BatchRepository extends JpaRepository<Batch,Long>{

}
