package com.sathya.restapi.Rest_Project.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.Rest_Project.model.EmployeeModel;
import com.sathya.restapi.Rest_Project.repository.EmployeeRepository;


@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository employeeRepository;
	EmployeeModel empmodel;

//********************  POST EMPLOYEE DETAILS  *****************************
	
	public EmployeeModel SaveEmployeeData(EmployeeModel employee) {
		
		 
	        return employeeRepository.save(employee);
	    }
	
//********************  GET EMPLOYEE by id  *****************************

public EmployeeModel getEmployeeById(Long id) {
	Optional<EmployeeModel> optEmp= employeeRepository.findById(id);
	return optEmp.orElseThrow(()->new RuntimeException("Not Found"));
	
	
}
	
//********************  GET ALL EMPLOYEES  *****************************
	
	public List<EmployeeModel> getAllDetails(){
		List<EmployeeModel> employee=employeeRepository.findAll();
		return employee;
	}

//********************  DELETE EMPLOYEE BY ID  *****************************
	
	public void deleteEmpById(long id) {
		employeeRepository.deleteById(id);
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		}else {
			throw new RuntimeException("Not Found");
		}
		
	}

	
	
//********************  PUT EMPLOYEE BY ID  *****************************
	
	public EmployeeModel updateEmployeeDetails(Long id, EmployeeModel newemployee) {
		Optional<EmployeeModel> employee=employeeRepository.findById(id);
		EmployeeModel existedEmployee= employee.orElseThrow(()->new RuntimeException("Not Found"));
		existedEmployee.setName(newemployee.getName());
		existedEmployee.setGender(newemployee.getGender());
		existedEmployee.setDept(newemployee.getDept());
		existedEmployee.setSalary(newemployee.getSalary());
		return employeeRepository.save(existedEmployee);
	}
	
//********************  PATCH  *****************************
	public EmployeeModel patchEmployeeDetails(Long id, Map<String, Object> updates) {
	    EmployeeModel existedEmployee = employeeRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

	    updates.forEach((k, value) -> {
	        switch (k) {
	            case "name" -> existedEmployee.setName((String) value);
	            case "gender" -> existedEmployee.setGender((String) value);
	            case "dept" -> existedEmployee.setDept((String) value);
	            case "salary" -> existedEmployee.setSalary(Double.valueOf(value.toString()));
	            default -> throw new IllegalArgumentException("Invalid field: " + k);
	        }
	    });

	    return employeeRepository.save(existedEmployee);
	}

	
//********************  COUNT  *****************************
	public long getcount() {
		return employeeRepository.count();	}

//********************  DELETE ALL  *****************************
	public void deleteAllEmployee() {
		employeeRepository.deleteAll();
		
	}

	public List<EmployeeModel> saveAllEmp(List<EmployeeModel> emp) {
		return employeeRepository.saveAll(emp);
		
	}

	

}
