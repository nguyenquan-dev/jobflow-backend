package com.jobflow.backend.dto.job;

public class JobResponse {
	
	private Integer id;
	private String title;
	private String description;
	private String location;
	private String employerName;

	public JobResponse() {
	}

	public JobResponse(Integer id, String title, String description, String location, String employerName) {
		super();
		this.id = id;
		this.title = title;
		this.description = description;
		this.location = location;
		this.employerName = employerName;
	}
	
	public Integer getId() {
		return id;
	}
	public String getTitle() {
		return title;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {return description;}
	public String getLocation() {
		return location;
	}
	public String getEmployerName() {
		return employerName;
	}
	
}
