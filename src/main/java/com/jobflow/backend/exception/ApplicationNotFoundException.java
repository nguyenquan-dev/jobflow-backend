package com.jobflow.backend.exception;

public class ApplicationNotFoundException extends RuntimeException{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ApplicationNotFoundException(int id) {
		
		super("Application with id " + id + " was not found");
		
	}
	
}
