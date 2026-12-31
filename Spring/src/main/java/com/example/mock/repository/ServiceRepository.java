package com.example.mock.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mock.model.ServiceRequest;

public interface ServiceRepository extends JpaRepository<ServiceRequest, Long>{

}
