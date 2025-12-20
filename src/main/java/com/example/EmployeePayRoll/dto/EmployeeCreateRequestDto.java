package com.example.EmployeePayRoll.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
public class EmployeeCreateRequestDto {
	@NotBlank(message = "Name must not be blank")
	private String name;
	@NotBlank(message = "Department must not be blank")
	private String department;
	@NotNull(message = "Basic Salary is required")
	@Min(value = 1, message = "Basic Salary must be greater than 0")
	private Double basicSalary;
	@NotNull(message = "Expereince Years is required")
	@Min(value = 0, message = "Experience Years must be greater than 0")
	private Integer experienceYears;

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

	public EmployeeCreateRequestDto(@NotBlank(message = "Name must not be blank") String name,
			@NotBlank(message = "Department must not be blank") String department,
			@NotNull(message = "Basic Salary is required") @Min(value = 1, message = "Basic Salary must be greater than 0") Double basicSalary,
			@NotNull(message = "Expereince Years is required") @Min(value = 0, message = "Experience Years must be greater than 0") Integer experienceYears) {
		super();
		this.name = name;
		this.department = department;
		this.basicSalary = basicSalary;
		this.experienceYears = experienceYears;
	}

	public EmployeeCreateRequestDto() {
		super();
	}

}
