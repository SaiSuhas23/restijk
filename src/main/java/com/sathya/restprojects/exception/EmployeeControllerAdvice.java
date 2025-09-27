package com.sathya.restprojects.exception;

import java.io.ObjectInputStream.GetField;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.validation.FieldError;

import com.sathya.restprojects.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice 
{
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
						     .header("error info", "employee not there")
						     .body(apiErrorResponse);
	}
	
	
	@ExceptionHandler(IllegalDeptException.class)
	public ResponseEntity<APIErrorResponse> DeptNotFound(IllegalDeptException ie)
	{
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ie.getMessage());
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("info", "Argument is illegal")
							 .body(apiErrorResponse);
		
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException me)
	{
		Map<String, String> errors = new HashMap<>();
		
		me.getBindingResult().getAllErrors().forEach(
			error ->
			{
				String message = error.getDefaultMessage();
				
				String fieldName =((FieldError) error).getField();
						
				errors.put(fieldName, message);
			});
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
							 .header("error info", "Validations are fail")
							 .body(errors);
	}
}
