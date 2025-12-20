package com.example.EmployeePayRoll.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmployeePayRoll.dto.BonusCalculationDto;
import com.example.EmployeePayRoll.dto.EmployeeCreateRequestDto;
import com.example.EmployeePayRoll.dto.EmployeeResponseDto;
import com.example.EmployeePayRoll.dto.SalaryBreakdownDto;
import com.example.EmployeePayRoll.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping("/listPost")
	public ResponseEntity<List<EmployeeResponseDto>> createManyEmployees(
			@RequestBody List<EmployeeCreateRequestDto> requestDto) {
		List<EmployeeResponseDto> createdEmployee = employeeService.createManyEmployee(requestDto);
		return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);

	}

	@PostMapping
	public ResponseEntity<EmployeeResponseDto> createEmployee(@RequestBody EmployeeCreateRequestDto requestDto) {
		EmployeeResponseDto createdEmployee = employeeService.createEmployee(requestDto);
		return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);

	}

	@GetMapping
	public ResponseEntity<List<EmployeeResponseDto>> getAll() {
		List<EmployeeResponseDto> EmployeeAll = employeeService.getAllEmployee();
		return new ResponseEntity<List<EmployeeResponseDto>>(EmployeeAll, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDto> getById(@PathVariable Long id) {
		EmployeeResponseDto employeeById = employeeService.getEmployeeById(id);
		return new ResponseEntity<>(employeeById, HttpStatus.OK);
	}

	@PutMapping("/{id}")
	public ResponseEntity<EmployeeResponseDto> updateById(@PathVariable Long id,
			@RequestBody EmployeeCreateRequestDto requestDto) {
		EmployeeResponseDto updateEmployee = employeeService.updateEmployee(id, requestDto);
		return new ResponseEntity<>(updateEmployee, HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		employeeService.deleteEmployee(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}

	@GetMapping("/{id}/salary-breakdown")
	public ResponseEntity<SalaryBreakdownDto> calculations(@PathVariable Long id) {
		SalaryBreakdownDto calculated = employeeService.calculateSalaryBreakdown(id);
		return new ResponseEntity<>(calculated, HttpStatus.OK);
	}

	@GetMapping("/{id}/bonus-calculation")
	public ResponseEntity<BonusCalculationDto> calculateBonus(@PathVariable Long id) {
		BonusCalculationDto calculatedBonus = employeeService.calculateBonus(id);
		return new ResponseEntity<>(calculatedBonus, HttpStatus.OK);
	}
}
