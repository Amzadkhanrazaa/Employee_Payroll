package com.example.EmployeePayRoll.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidSalaryException extends RuntimeException {
	public InvalidSalaryException(String message) {
		super(message);
	}

}
