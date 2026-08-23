package com.jobflow.backend.dto.application;

import com.jobflow.backend.entity.ApplicationStatus;

import jakarta.validation.constraints.NotNull;

public class UpdateApplicationStatusRequest {
	
	@NotNull(message = "Status is required")
	private ApplicationStatus status;

	public ApplicationStatus getStatus() {
		return status;
	}

	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}
	
}
