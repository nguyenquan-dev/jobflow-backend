package com.jobflow.backend.exception;

public class DuplicateApplicationException extends RuntimeException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DuplicateApplicationException(){
		
		super("You have already applied to this job");
		
	}
	
}
