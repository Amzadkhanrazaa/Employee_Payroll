package com.example.EmployeePayRoll.service;

import java.util.List;

import com.example.EmployeePayRoll.dto.BonusCalculationDto;
import com.example.EmployeePayRoll.dto.EmployeeCreateRequestDto;
import com.example.EmployeePayRoll.dto.EmployeeResponseDto;
import com.example.EmployeePayRoll.dto.SalaryBreakdownDto;

public interface EmployeeService {
	List<EmployeeResponseDto> createManyEmployee(List<EmployeeCreateRequestDto> requestDto);
	EmployeeResponseDto createEmployee(EmployeeCreateRequestDto requestDto);
	EmployeeResponseDto getEmployeeById(Long id);
	List<EmployeeResponseDto> getAllEmployee();
	EmployeeResponseDto updateEmployee(Long id,EmployeeCreateRequestDto requestDto);
	void deleteEmployee(Long id);
	SalaryBreakdownDto calculateSalaryBreakdown(Long id);
	BonusCalculationDto calculateBonus(Long id);
}

