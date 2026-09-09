package com.jobflow.backend.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jobflow.backend.dto.job.CreateJobRequest;
import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.service.JobService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@RestController
@Validated
@RequestMapping("/api/jobs")
public class JobController {
	
	private final JobService jobService;
	
	public JobController(JobService jobService) {
		
		this.jobService = jobService;
		
	}
	
	@GetMapping
	public Page<JobResponse> getJobs(@RequestParam(required = false) String keyword
									,@RequestParam(required = false) String location
									,@RequestParam(defaultValue = "0") @Min(0) int page
									,@RequestParam(defaultValue = "10") @Min(1) @Max(50)int size
									,@RequestParam(defaultValue = "id") String sortBy
									,@RequestParam(defaultValue = "desc") String direction){
		
		return jobService.searchJobs(keyword, location, page, size, sortBy, direction);
	}
	
	@GetMapping("/{jobId}")
	public JobResponse getJobById(@PathVariable Integer jobId){
		
		return jobService.getJobById(jobId);
		
	}
	
	@PostMapping
	public JobResponse createJob(@Valid @RequestBody CreateJobRequest request) {
		
		return jobService.createJob(request);
		
	}
	
	@PutMapping("/{jobId}")
	public JobResponse updateJob(@PathVariable Integer jobId
					  			,@Valid @RequestBody UpdateJobRequest request) {
			
		return jobService.updateJob(jobId, request);
		
	}
	
	@DeleteMapping("/{jobId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteJob(@PathVariable Integer jobId) {
		
		jobService.deleteJob(jobId);
		
	}

	@GetMapping("/my")
	public Page<JobResponse> getMyJobs(@RequestParam(defaultValue = "0") @Min(0) int page
									  ,@RequestParam(defaultValue = "10") @Min(1) @Max(50)int size
									  ,@RequestParam(defaultValue = "id") String sortBy
									  ,@RequestParam(defaultValue = "desc") String direction){

		return jobService.getMyJobs(page, size, sortBy, direction);
	}

}