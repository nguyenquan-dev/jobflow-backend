package com.jobflow.backend.exception;
 
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AccessDeniedException.class)
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public Map<String, Object> handleAccessDenied(AccessDeniedException ex){
		
		return Map.of(
			"status", 403,
			"error", "ACCESS_DENIED",
			"message", ex.getMessage()
		);
		
	}
	
	@ExceptionHandler(JobNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleJobNotFound(JobNotFoundException ex){
		
		return Map.of(
			   "status", 404,
			   "error", "JOB_NOT_FOUND",
			   "message", ex.getMessage());
		
	}
	
	@ExceptionHandler(ApplicationNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleApplicationNotFound(ApplicationNotFoundException ex){
		
		return Map.of(
			"status", 404,
			"error", "APPLICATION_NOT_FOUND",
			"message", ex.getMessage()	);
		
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public Map<String, Object> handleResourceNotFound(ResourceNotFoundException ex){

		return Map.of(
				"status", 404,
				"error", "RESOURCE_NOT_FOUND",
				"message", ex.getMessage());
	}
	
	@ExceptionHandler(DuplicateApplicationException.class)
	@ResponseStatus(HttpStatus.CONFLICT)
	public Map<String, Object> handleDuplicateApplication(DuplicateApplicationException ex){
		
		return Map.of(
			"status", 409,
			"error", "DUPLICATE_APPLICATION",
			"message", ex.getMessage());
		
	}
	
	@ExceptionHandler(InvalidApplicationStatusException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, Object> handleInvalidApplicationStatus(InvalidApplicationStatusException ex){
		
		return Map.of(
			"status", 400,
			"error", "INVALID_APPLICATION_STATUS",
			"message", ex.getMessage());
		
	}
		
}
