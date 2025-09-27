package com.sathya.restprojects.controller;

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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restprojects.model.Employee;

import com.sathya.restprojects.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController 
{
	
	@Autowired
	EmployeeService employeeService;
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee)
	{
		Employee savedEmployee = employeeService.serviceSaveEmployee(employee);
		return ResponseEntity.status(HttpStatus.CREATED)
				             .header("info", "Data saved successfully")
				             .body(savedEmployee);
	}
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getEmployee()
	{
		List<Employee> allEmployees = employeeService.getEmployees();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data retrived successfully.....")
							 .body(allEmployees);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable("id") Long id)
	{
		Employee employee = employeeService.getEmployeeById(id);
		
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "data got successfully")
							 .body(employee);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable("id") Long id)
	{
		employeeService.deleteEmployeeById(id);
		return ResponseEntity.noContent().build();
	}
	
	
	@PutMapping("{id}")
	public ResponseEntity<Employee> updateById(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails)
	{
		Employee employee = employeeService.updateEmployeeById(id, updateEmployeeDetails);
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data updated successfully")
							 .body(employee);
	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updatePartialData(@PathVariable("id") Long id, @RequestBody Map<String, Object> updateDetails)
	{
		Employee employee = employeeService.updatePartialEmployeeData(id, updateDetails);
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Partial data updated successfully")
							 .body(employee);
	}
	
	
	//count
	@GetMapping("/count")
	public ResponseEntity<Long> getCount()
	{
		Long employeesCount = employeeService.getEmployeesCount();
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Got Employees Count")
							 .body(employeesCount);
	}
	
	
	//To Delete All Employees
	@DeleteMapping("/deleteAll")
	public ResponseEntity<Void> deleteEmployee()
	{
		employeeService.deleteAllEmployees();
		return ResponseEntity.status(HttpStatus.NO_CONTENT)
							 .header("info", "deleted all employees")
							 .build();
	}
	
	
	//To save All Employees
	@PostMapping("/saveAll")
	public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody List<Employee> employees)
	{
		List<Employee> saveAllEmployeesData = employeeService.saveAllEmployeesData(employees);
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "saved all employees")
							 .body(saveAllEmployeesData);
	}
	
}
