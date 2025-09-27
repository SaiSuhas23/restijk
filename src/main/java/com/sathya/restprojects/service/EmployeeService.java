package com.sathya.restprojects.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restprojects.exception.EmployeeNotFoundException;
import com.sathya.restprojects.exception.IllegalDeptException;
import com.sathya.restprojects.model.Employee;
import com.sathya.restprojects.repository.EmployeeRepository;

@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;

	public Employee serviceSaveEmployee(Employee employee) {
//		if(!employee.getDept().equalsIgnoreCase("Hr") && !employee.getDept().equalsIgnoreCase("dev") && !employee.getDept().equalsIgnoreCase("tester"))
//		{
//			throw new IllegalDeptException("Argument is illegal");
//		}
//		
//		
//		//2.
//		if(employee.getDept().equalsIgnoreCase("hr") || employee.getDept().equalsIgnoreCase("dev") || employee.getDept().equalsIgnoreCase("tester"))
//		{
//			String formattedString = employee.getDept().substring(0,1).toUpperCase()+employee.getDept().substring(1).toLowerCase();
//			employee.setDept(formattedString);
//		}
//		
//		
//		//3.
//		if(employee.getSalary()>30000)
//		{
//			employee.setSalary(employee.getSalary()+employee.getSalary()*1.10);
//		}
//		
//		//4.
//		if(employee.getGender().equalsIgnoreCase("male") || employee.getGender().equalsIgnoreCase("female"))
//		{
//			employee.setGender(employee.getGender().substring(0,1).toUpperCase());
//		}

		Employee employees = employeeRepository.save(employee);
		return employees;
	}

	public List<Employee> getEmployees() {
		List<Employee> employees = employeeRepository.findAll();
		return employees;
	}

	public Employee getEmployeeById(Long id)
	{
		Optional<Employee> optionalEmp = employeeRepository.findById(id);
		
		Employee employee = optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("Employee with" + id + "is not there"));
		return employee;
	}
	

	public void deleteEmployeeById(Long id) {
		if (employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
		} else {
			throw new EmployeeNotFoundException("Employee with " + id + " is not there");
		}
	}

	public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
		Optional<Employee> optionalEmployeee = employeeRepository.findById(id);

		Employee existingEmployee = optionalEmployeee
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with " + id + "is not there"));

		existingEmployee.setName(updateEmployeeDetails.getName());
		existingEmployee.setSalary(updateEmployeeDetails.getSalary());
		existingEmployee.setDept(updateEmployeeDetails.getDept());
		existingEmployee.setGender(updateEmployeeDetails.getGender());

		Employee updatedEmployee = employeeRepository.save(existingEmployee);
		return updatedEmployee;
	}

	public Employee updatePartialEmployeeData(Long id, Map<String, Object> updateDetails) {
		Optional<Employee> optionalEmployee = employeeRepository.findById(id);

		Employee existingEmployee = optionalEmployee
				.orElseThrow(() -> new EmployeeNotFoundException("Employee with " + id + "is not there"));

		updateDetails.forEach((k, v) -> {
			switch (k) {
			case "name":
				existingEmployee.setName((String) v);
				break;

			case "salary":
				existingEmployee.setSalary((double) v);
				break;

			case "dept":
				existingEmployee.setDept((String) v);
				break;

			case "gender":
				existingEmployee.setGender((String) v);
				break;

			default:
				throw new IllegalDeptException("Argument is illegal");
			}
		}

		);

		return employeeRepository.save(existingEmployee);
	}

	public Long getEmployeesCount() {
		long count = employeeRepository.count();

		return count;
	}

	public void deleteAllEmployees() {
		employeeRepository.deleteAll();
	}

	public List<Employee> saveAllEmployeesData(List<Employee> employees) {
		List<Employee> employeesData = employeeRepository.saveAll(employees);
		return employeesData;
	}
}
