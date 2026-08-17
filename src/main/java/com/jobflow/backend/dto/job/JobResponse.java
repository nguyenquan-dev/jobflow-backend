package com.jobflow.backend.dto.job;

public class JobResponse {
	
	private Integer id;
	private String title;
	private String location;
	
	public JobResponse(Integer id, String title, String location) {
		super();
		this.id = id;
		this.title = title;
		this.location = location;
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
	
	
}
