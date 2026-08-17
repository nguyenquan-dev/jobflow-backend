package com.jobflow.backend.dto.job;

import jakarta.validation.constraints.NotBlank;

public class CreateJobRequest {
	
	@NotBlank(message = "title is required")
	private String title;
	
	@NotBlank(message = "location is required")
	private String location;
	
	public CreateJobRequest() {
		
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
	
	

}
