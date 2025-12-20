package com.example.EmployeePayRoll.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Data
public class SalaryBreakdownDto {
	
	private Long employeeId;
	
	private Double basicSalary;
	
	private Double hra;
	
	private Double pf;
	
	private Double grossSalary;

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public Double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(Double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public Double getHra() {
		return hra;
	}

	public void setHra(Double hra) {
		this.hra = hra;
	}

	public Double getPf() {
		return pf;
	}

	public void setPf(Double pf) {
		this.pf = pf;
	}

	public Double getGrossSalary() {
		return grossSalary;
	}

	public void setGrossSalary(Double grossSalary) {
		this.grossSalary = grossSalary;
	}

	public SalaryBreakdownDto(Long employeeId, Double basicSalary, Double hra, Double pf, Double grossSalary) {
		super();
		this.employeeId = employeeId;
		this.basicSalary = basicSalary;
		this.hra = hra;
		this.pf = pf;
		this.grossSalary = grossSalary;
	}

	public SalaryBreakdownDto() {
		super();
	}
	
}
