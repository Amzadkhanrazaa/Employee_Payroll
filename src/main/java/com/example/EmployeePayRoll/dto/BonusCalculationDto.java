package com.example.EmployeePayRoll.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BonusCalculationDto {

	private Long employeeId;

	private double experienceYears;

	private double bonusAmount;

	private double finalSalaryAfterBonus;

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public double getExperienceYears() {
		return experienceYears;
	}

	public void setExperienceYears(double experienceYears) {
		this.experienceYears = experienceYears;
	}

	public double getBonusAmount() {
		return bonusAmount;
	}

	public void setBonusAmount(double bonusAmount) {
		this.bonusAmount = bonusAmount;
	}

	public double getFinalSalaryAfterBonus() {
		return finalSalaryAfterBonus;
	}

	public void setFinalSalaryAfterBonus(double finalSalaryAfterBonus) {
		this.finalSalaryAfterBonus = finalSalaryAfterBonus;
	}

	public BonusCalculationDto(Long employeeId, double experienceYears, double bonusAmount,
			double finalSalaryAfterBonus) {
		super();
		this.employeeId = employeeId;
		this.experienceYears = experienceYears;
		this.bonusAmount = bonusAmount;
		this.finalSalaryAfterBonus = finalSalaryAfterBonus;
	}

	public BonusCalculationDto() {
		super();
	}

}
