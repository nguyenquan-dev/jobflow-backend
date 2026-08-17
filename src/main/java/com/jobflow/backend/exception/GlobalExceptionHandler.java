package com.jobflow.backend.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(JobNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleJobNotFound(JobNotFoundException ex){
		
		return Map.of(
			   "status", 404,
			   "error", "JOB_NOT_FOUND",
			   "message", ex.getMessage());
		
	}
}
