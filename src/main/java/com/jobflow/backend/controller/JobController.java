package com.jobflow.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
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
	
	@GetMapping("/api/jobs/{jobId}")
	public JobResponse getJobById(@PathVariable Integer jobId){
		
		return jobService.getJobById(jobId);
		
	}
	
	@PostMapping("/api/jobs")
	public JobResponse createJob(@Valid @RequestBody CreateJobRequest request) {
		
		return jobService.createJob(request);
		
	}
	
	@PutMapping("/api/jobs/{jobId}")
	public JobResponse updateJob(@PathVariable Integer jobId
					  			,@Valid @RequestBody UpdateJobRequest request) {
			
		return jobService.updateJob(jobId, request);
		
	}
	
	@DeleteMapping("/api/jobs/{jobId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteJob(@PathVariable Integer jobId) {
		
		jobService.deleteJob(jobId);
		
	}
	
//	@GetMapping("/api/debug")
//	public Object debug(Authentication authentication) {
//	    return Map.of(
//	        "name", authentication.getName(),
//	        "authenticated", authentication.isAuthenticated(),
//	        "authorities", authentication.getAuthorities()
//	    );
//	}

	
}