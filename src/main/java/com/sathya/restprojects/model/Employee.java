package com.sathya.restprojects.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Employee
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@NotBlank(message = "Name cannot be blank")
	@Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
	private String name;
	
	
	@Column
	@Min(value = 0, message = "Salary must be positive")
	private double salary;
	
	
	@NotBlank(message = "Department cannot be blank")
	@Pattern(regexp = "HR|DEV|TESTER", message = "Department must be HR, DEV, or TESTER")
	private String dept;
	
	
	@NotBlank(message = "Gender cannot be blank")
	@Pattern(regexp = "M|F", message = "Gender must be M (Male) or F (Female)")
	private String gender;
	

}
