package com.jobflow.backend.dto.job;

import jakarta.validation.constraints.NotBlank;

public class CreateJobRequest {
	
	@NotBlank(message = "title is required")
	private String title;

	@NotBlank(message = "location is required")
	private String location;

	@NotBlank(message = "description is required")
	private String description;
	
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

	public String getDescription() { return description; }

	public void setDescription(String description) {
		this.description = description;
	}
}
