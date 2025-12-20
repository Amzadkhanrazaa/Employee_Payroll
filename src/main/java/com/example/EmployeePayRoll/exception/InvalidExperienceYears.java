package com.example.EmployeePayRoll.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidExperienceYears extends RuntimeException{
	public InvalidExperienceYears(String message) {
		super(message);
	}

}
