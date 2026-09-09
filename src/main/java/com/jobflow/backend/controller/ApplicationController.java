package com.jobflow.backend.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jobflow.backend.dto.application.ApplicationResponse;
import com.jobflow.backend.dto.application.UpdateApplicationStatusRequest;
import com.jobflow.backend.service.ApplicationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ApplicationController {

	private final ApplicationService applicationService;
	
	public ApplicationController(ApplicationService applicationService) {
		
		this.applicationService = applicationService;
		
	}
	
	@PostMapping("/jobs/{jobId}/applications")
	@ResponseStatus(HttpStatus.CREATED)
	public ApplicationResponse applyToJob(@PathVariable Integer jobId) {
		
		return applicationService.applyToJob(jobId);
		
	}
	
	@GetMapping("/applications/me")
	public List<ApplicationResponse> getMyApplications(){
		
		return applicationService.getMyApplications();
		
	}

	@GetMapping("/applications/employer")
	public Page<ApplicationResponse> getEmployerApplications(
			@PageableDefault(size = 10) Pageable pageable
	) {
		return applicationService.getEmployerApplications(pageable);
	}


	@GetMapping("/jobs/{jobId}/applications")
	public List<ApplicationResponse> getApplicationsForJob(@PathVariable Integer jobId){
		
		return applicationService.getApplicationsForJob(jobId);
		
	}
	
	@PatchMapping("/applications/{applicationId}/status")
	public ApplicationResponse updateStatus(@PathVariable Integer applicationId
										   , @Valid @RequestBody UpdateApplicationStatusRequest request) {
		
		return applicationService.updateStatus(applicationId, request.getStatus());
		
	}
	
}
