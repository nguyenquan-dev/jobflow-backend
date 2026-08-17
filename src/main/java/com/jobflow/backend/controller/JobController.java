package com.jobflow.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jobflow.backend.dto.job.CreateJobRequest;
import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.service.JobService;

import jakarta.validation.Valid;

@RestController
public class JobController {
	
	private final JobService jobService;
	
	public JobController(JobService jobService) {
		
		this.jobService = jobService;
		
	}
	
	@GetMapping("/api/jobs")
	public List<JobResponse> getAllJobs(){
		
		return jobService.getAllJobs();
		
	}
	
	@GetMapping("/api/jobs/{id}")
	public JobResponse getJobById(@PathVariable Integer id){
		
		return jobService.getJobById(id);
		
	}
	
	@PostMapping("/api/jobs")
	public JobResponse createJob(@Valid @RequestBody CreateJobRequest request) {
		
		return jobService.createJob(request);
		
	}
	
	@PutMapping("/api/jobs/{id}")
	public JobResponse updateJob(@PathVariable Integer id
					  			,@Valid @RequestBody UpdateJobRequest request) {
			
		return jobService.updateJob(id, request);
		
	}
	
	@DeleteMapping("api/jobs/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteJob(@PathVariable Integer id) {
		
		jobService.deleteJob(id);
		
	}
	
}