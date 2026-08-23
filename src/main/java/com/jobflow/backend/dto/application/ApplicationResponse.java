package com.jobflow.backend.dto.application;

import java.time.LocalDateTime;

import com.jobflow.backend.entity.ApplicationStatus;

public class ApplicationResponse {

	private Integer id;
	private Integer jobId;
	private String title;
	
	private Integer candidateId;
	private String candidateName;
	
	private ApplicationStatus status;
	private LocalDateTime appliedAt;
	
	public ApplicationResponse(Integer id, Integer jobId, String title, Integer candidateId, String candidateName,
			ApplicationStatus status, LocalDateTime appliedAt) {
		super();
		this.id = id;
		this.jobId = jobId;
		this.title = title;
		this.candidateId = candidateId;
		this.candidateName = candidateName;
		this.status = status;
		this.appliedAt = appliedAt;
	}

	public Integer getId() {
		return id;
	}

	public Integer getJobId() {
		return jobId;
	}

	public String getTitle() {
		return title;
	}

	public Integer getCandidateId() {
		return candidateId;
	}

	public String getCandidateName() {
		return candidateName;
	}

	public ApplicationStatus getStatus() {
		return status;
	}

	public LocalDateTime getAppliedAt() {
		return appliedAt;
	}
	
}
