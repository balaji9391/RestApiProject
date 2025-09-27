package com.sathya.restapi.Rest_Project.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.Rest_Project.model.EmployeeModel;
import com.sathya.restapi.Rest_Project.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
public class EmployeeController {
	
	@Autowired
	EmployeeService employeeService;
	
//********************  POST EMPLOYEE DETAILS  *****************************
	
	@PostMapping("/save")
	public void saveEmployee(@RequestBody @Valid EmployeeModel employee) {
	
		employeeService.SaveEmployeeData(employee);
	}
	
//********************  GET EMPLOYEE by id  *****************************
@GetMapping("/{id}")	
public EmployeeModel getEmpDetailsById(@PathVariable("id") long id) {
	return employeeService.getEmployeeById(id);
}
//********************  GET ALL EMPLOYEES  *****************************

	@GetMapping("/getAll")
	public ResponseEntity<List<EmployeeModel>> getEmployee(){
		List<EmployeeModel> employee=employeeService.getAllDetails();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info","data retrived successfully")
							 .body(employee);
	}
	
//********************  DELETE EMPLOYEE BY ID  *****************************

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable("id") long id){
		employeeService.deleteEmpById(id);
		return ResponseEntity.noContent().build();
	}
	
//********************  PUT EMPLOYEE BY ID  *****************************
	@PutMapping("/{id}")
	public ResponseEntity<EmployeeModel> updateEmployee(@PathVariable("id") Long id,@RequestBody EmployeeModel newemployee){
		EmployeeModel emp= employeeService.updateEmployeeDetails(id,newemployee);
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Updated successfully")
							 .body(emp);
	}
	



//*******************  PATCH EMPLOYEE BY ID   ***************************

@PatchMapping("/{id}")
public ResponseEntity<EmployeeModel> patchEmployee(@PathVariable("id") Long id,@RequestBody Map<String, Object> updates) {

    EmployeeModel emp = employeeService.patchEmployeeDetails(id, updates);

    return ResponseEntity.status(HttpStatus.OK)
                         .header("info", "Patched successfully")
                         .body(emp);
}

//*******************   Save All   ***************************
@PostMapping("/saveAll")
public ResponseEntity<List<EmployeeModel>> saveAllEmployee(List<EmployeeModel> emp){
	List<EmployeeModel> empModel= employeeService.saveAllEmp(emp);
	return ResponseEntity.ok(empModel);
}

//*******************   DELETE All   ***************************
@DeleteMapping("/DeleteAll")
public ResponseEntity<String> deleteAll(){
	employeeService.deleteAllEmployee();
	return ResponseEntity.status(HttpStatus.NO_CONTENT)
						 .header("info","No content")
						 .body("empty");
						 
}
//*******************   EMPLOYEE COUNT   ***************************
	@GetMapping("/getcount")
	public ResponseEntity<Long> employeeCount(){
		long temp=employeeService.getcount();
		return ResponseEntity.ok(temp);
	}
}
