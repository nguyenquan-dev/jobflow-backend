package com.jobflow.backend.dto.job;

public class JobResponse {
	
	private Integer id;
	private String title;
	private String location;
	private String employerName;
	
	public JobResponse(Integer id, String title, String location, String employerName) {
		super();
		this.id = id;
		this.title = title;
		this.location = location;
		this.employerName = employerName;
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
	public String getEmployerName() {
		return employerName;
	}
	
}
