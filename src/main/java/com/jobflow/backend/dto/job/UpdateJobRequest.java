package com.jobflow.backend.dto.job;

import jakarta.validation.constraints.NotBlank;

public class UpdateJobRequest {
	
	@NotBlank(message = "title is required")
	private String title;
	
	@NotBlank(message = "location is required")
	private String location;

	private String desciption;
	
	public UpdateJobRequest() {}

	public String getTitle() {
		return title;
	}

	public String getLocation() {
		return location;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDesciption() {
		return desciption;
	}

	public void setDesciption(String desciption) {
		this.desciption = desciption;
	}
}
