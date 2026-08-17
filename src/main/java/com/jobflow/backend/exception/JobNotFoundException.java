package com.jobflow.backend.exception;

public class JobNotFoundException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public JobNotFoundException(int id) {
		
		super("Job with id " + id + " was not found");
	}
	
}
