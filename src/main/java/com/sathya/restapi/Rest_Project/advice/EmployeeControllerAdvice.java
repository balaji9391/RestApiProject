package com.sathya.restapi.Rest_Project.advice;

import java.io.ObjectInputStream.GetField;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.Rest_Project.exception.EmployeeNotFoundException;
import com.sathya.restapi.Rest_Project.model.ApiErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		ApiErrorResponse apiErrorResponse=new ApiErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .body(apiErrorResponse);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiErrorResponse> handleIllegal(IllegalArgumentException ex){
		ApiErrorResponse apiErrorResponse=new ApiErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .body(apiErrorResponse);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleException(MethodArgumentNotValidException ex){
		Map<String, String> errors=new HashMap<>();
		ex.getBindingResult()
		  .getAllErrors()
		  .forEach(error->{
			  String fieldName=((FieldError)error).getField();
			  String message=error.getDefaultMessage();
		errors.put(fieldName, message);
		});
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .body(errors);
	}
	
	
	
	

}
