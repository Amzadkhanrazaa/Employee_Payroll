package com.example.EmployeePayRoll.entity;

import com.example.EmployeePayRoll.exception.EmployeeNotFoundException;
import com.example.EmployeePayRoll.exception.InvalidExperienceYears;
import com.example.EmployeePayRoll.exception.InvalidSalaryException;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
@Table(name = "Employee")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String department;
	private Double basicSalary;
	private Integer experienceYears;
	
	public void validate() {
		if(name == null || name.trim().isEmpty()) {
			throw new EmployeeNotFoundException("Name must not be blank");
		}
		if(department == null || department.trim().isEmpty()) {
			throw new EmployeeNotFoundException("Department name must not be blank");
		}
		if(basicSalary == null || basicSalary <= 0) {
			throw new InvalidSalaryException("BasicSalary must be 0 or greater than 0");
		}
		if(experienceYears == null || experienceYears <0) {
			throw new InvalidExperienceYears("Experience Years must be 0 or greater than 0");
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public Double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(Double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public Integer getExperienceYears() {
		return experienceYears;
	}

	public void setExperienceYears(Integer experienceYears) {
		this.experienceYears = experienceYears;
	}

	public Employee(Long id, String name, String department, Double basicSalary, Integer experienceYears) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.basicSalary = basicSalary;
		this.experienceYears = experienceYears;
	}

	public Employee() {
		super();
	}
}
