package com.jobflow.backend.dto.job;

import com.jobflow.backend.entity.User;

public class JobResponse {
	
	private Integer id;
	private String title;
	private String location;
	private User employer;
	
	public JobResponse(Integer id, String title, String location, User employer) {
		super();
		this.id = id;
		this.title = title;
		this.location = location;
		this.employer = employer;
	}

	public Integer getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getLocation() {
		return location;
	}

	public User getEmployer() {
		return employer;
	}
	
	
}
