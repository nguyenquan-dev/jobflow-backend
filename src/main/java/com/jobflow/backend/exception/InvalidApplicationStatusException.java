package com.jobflow.backend.exception;

public class InvalidApplicationStatusException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvalidApplicationStatusException(String message) {
		
		super(message);
		
	}
	
}
