package com.example.EmployeePayRoll.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
public class EmployeeResponseDto {
	private long id; 
	private String name ;
	private String department;
	private double basicSalary;
	private int experienceYears;
	public long getId() {
		return id;
	}
	public void setId(long id) {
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
	public double getBasicSalary() {
		return basicSalary;
	}
	public void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}
	public int getExperienceYears() {
		return experienceYears;
	}
	public void setExperienceYears(int experienceYears) {
		this.experienceYears = experienceYears;
	}
	public EmployeeResponseDto(long id, String name, String department, double basicSalary, int experienceYears) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.basicSalary = basicSalary;
		this.experienceYears = experienceYears;
	}

	public EmployeeResponseDto() {
		super();
	}
}
