package com.sathya.restapi.Rest_Project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathya.restapi.Rest_Project.model.EmployeeModel;


public interface EmployeeRepository extends JpaRepository<EmployeeModel, Long>{
	

}
