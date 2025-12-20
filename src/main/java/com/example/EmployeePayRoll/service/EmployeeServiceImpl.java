package com.example.EmployeePayRoll.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.EmployeePayRoll.dto.BonusCalculationDto;
import com.example.EmployeePayRoll.dto.EmployeeCreateRequestDto;
import com.example.EmployeePayRoll.dto.EmployeeResponseDto;
import com.example.EmployeePayRoll.dto.SalaryBreakdownDto;
import com.example.EmployeePayRoll.entity.Employee;
import com.example.EmployeePayRoll.exception.EmployeeNotFoundException;
import com.example.EmployeePayRoll.exception.InvalidExperienceYears;
import com.example.EmployeePayRoll.exception.InvalidSalaryException;
import com.example.EmployeePayRoll.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	@Override
	public List<EmployeeResponseDto> createManyEmployee(List<EmployeeCreateRequestDto> listOfRequestDto) {

		List<EmployeeResponseDto> employeeResponseDtoList = new ArrayList<>();
		
		for(EmployeeCreateRequestDto requestDto : listOfRequestDto) {
			Employee employee = new Employee();
			employee.setName(requestDto.getName());
			employee.setDepartment(requestDto.getDepartment());
			employee.setBasicSalary(requestDto.getBasicSalary());
			employee.setExperienceYears(requestDto.getExperienceYears());

			employee.validate();

			Employee savedEmployee = employeeRepository.save(employee);
			EmployeeResponseDto responseDto = new EmployeeResponseDto();
			responseDto.setId(savedEmployee.getId());
			responseDto.setName(savedEmployee.getName());
			responseDto.setDepartment(savedEmployee.getDepartment());
			responseDto.setBasicSalary(savedEmployee.getBasicSalary());
			responseDto.setExperienceYears(savedEmployee.getExperienceYears());
			employeeResponseDtoList.add(responseDto);
			
		}		
		return employeeResponseDtoList;
	}

	@Override
	public EmployeeResponseDto createEmployee(EmployeeCreateRequestDto requestDto) {

		Employee employee = new Employee();
		employee.setName(requestDto.getName());
		employee.setDepartment(requestDto.getDepartment());
		employee.setBasicSalary(requestDto.getBasicSalary());
		employee.setExperienceYears(requestDto.getExperienceYears());

		employee.validate();

		Employee savedEmployee = employeeRepository.save(employee);
		return new EmployeeResponseDto(savedEmployee.getId(), savedEmployee.getName(), savedEmployee.getDepartment(),
				savedEmployee.getBasicSalary(), savedEmployee.getExperienceYears());
	}

	@Override
	public EmployeeResponseDto getEmployeeById(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee Not found with id: " + id));
		return new EmployeeResponseDto(employee.getId(), employee.getName(), employee.getDepartment(),
				employee.getBasicSalary(), employee.getExperienceYears());

	}

	@Override
	public List<EmployeeResponseDto> getAllEmployee() {
		return employeeRepository
				.findAll().stream().map(employee -> new EmployeeResponseDto(employee.getId(), employee.getName(),
						employee.getDepartment(), employee.getBasicSalary(), employee.getExperienceYears()))
				.collect(Collectors.toList());

	}

	@Override
	public EmployeeResponseDto updateEmployee(Long id, EmployeeCreateRequestDto requestDto) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
		employee.setName(requestDto.getName());
		employee.setDepartment(requestDto.getDepartment());
		employee.setBasicSalary(requestDto.getBasicSalary());
		employee.setExperienceYears(requestDto.getExperienceYears());

		employee.validate();
		Employee update = employeeRepository.save(employee);
		return new EmployeeResponseDto(update.getId(), update.getName(), update.getDepartment(),
				update.getBasicSalary(), update.getExperienceYears());
	}

	@Override
	public void deleteEmployee(Long id) {
		// TODO Auto-generated method stub
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
		employeeRepository.delete(employee);

	}

	@Override
	public SalaryBreakdownDto calculateSalaryBreakdown(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
		if (employee.getBasicSalary() <= 0) {
			throw new InvalidSalaryException("Basic Salary must be greater than 0");
		}
		double basic = employee.getBasicSalary();
		double hra = basic * 0.20;
		double pf = basic * 0.12;
		double grossSalary = basic + hra - pf;

		return new SalaryBreakdownDto(employee.getId(), basic, hra, pf, grossSalary);
	}

	@Override
	public BonusCalculationDto calculateBonus(Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
		if (employee.getExperienceYears() < 0) {
			throw new InvalidExperienceYears("Experience should be greater than 0");
		}
		double basic = employee.getBasicSalary();
		double bonus;

		if (employee.getExperienceYears() >= 5) {
			bonus = basic * 0.15;
		} else {
			bonus = basic * 0.05;
		}
		double finalSalary = bonus + basic;
		return new BonusCalculationDto(employee.getId(), basic, bonus, finalSalary);
	}

}
