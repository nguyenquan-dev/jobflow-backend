package com.jobflow.backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.jobflow.backend.dto.application.ApplicationResponse;
import com.jobflow.backend.entity.Application;
import com.jobflow.backend.entity.ApplicationStatus;
import com.jobflow.backend.entity.Job;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.exception.ApplicationNotFoundException;
import com.jobflow.backend.exception.DuplicateApplicationException;
import com.jobflow.backend.exception.InvalidApplicationStatusException;
import com.jobflow.backend.exception.JobNotFoundException;
import com.jobflow.backend.mapper.ApplicationMapper;
import com.jobflow.backend.repository.ApplicationRepository;
import com.jobflow.backend.repository.JobRepository;
import com.jobflow.backend.repository.UserRepository;
import com.jobflow.backend.security.SecurityUtils;

@Service
public class ApplicationService {
	
	private final ApplicationRepository applicationRepository;
	private final JobRepository jobRepository;
	private final UserRepository userRepository;
	
	public ApplicationService(ApplicationRepository applicationRepository
							 ,JobRepository jobRepository
							 ,UserRepository userRepository) {
		
		this.applicationRepository = applicationRepository;
		this.jobRepository = jobRepository;
		this.userRepository = userRepository;
		
	}
	
	public ApplicationResponse applyToJob(int jobId) {
		
		String email = SecurityUtils.getCurrentUserEmail();
		User candidate = userRepository.findByEmail(email)
									   .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobNotFoundException(jobId));
		
		if(applicationRepository.existsByCandidateIdAndJobId(candidate.getId(), job.getId())) {
			
			throw new DuplicateApplicationException();
			
		}
		
		Application application = new Application();
		application.setCandidate(candidate);
		application.setJob(job);
		application.setStatus(ApplicationStatus.PENDING);
		application.setAppliedAt(LocalDateTime.now());
		
		Application savedApplication = applicationRepository.save(application);
		
		return ApplicationMapper.toResponse(savedApplication);
		
	}
	
	public List<ApplicationResponse> getMyApplications(){
		
		String email = SecurityUtils.getCurrentUserEmail();
		User candidate = userRepository.findByEmail(email)
									   .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		return applicationRepository.findByCandidateId(candidate.getId())
																.stream()
																.map(ApplicationMapper::toResponse)
																.toList();
		
	}
	
	public List<ApplicationResponse> getApplicationsForJob(int jobId){
		
		String email = SecurityUtils.getCurrentUserEmail();
		User employer = userRepository.findByEmail(email)
									  .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobNotFoundException(jobId));
		
		boolean isAdmin = employer.getRole() == Role.ADMIN;
		boolean isOwner = job.getEmployer().getId().equals(employer.getId());
		
		if(!isAdmin && !isOwner) {
			
			throw new AccessDeniedException("You do not have permission to view applications for this job");
			
		}
		
		return applicationRepository.findByJobId(jobId)
									.stream()
									.map(ApplicationMapper::toResponse)
									.toList();
		
	}
	
	public boolean isValidTransition(ApplicationStatus current, ApplicationStatus next) {
		
		return switch (current) {
		
			case PENDING -> next == ApplicationStatus.REVIEWING || next == ApplicationStatus.REJECTED;
			
			case REVIEWING -> next == ApplicationStatus.SHORTLISTED || next == ApplicationStatus.REJECTED;
			
			case SHORTLISTED -> next == ApplicationStatus.HIRED || next == ApplicationStatus.REJECTED;
			
			case HIRED, REJECTED -> false;
		
		};
		
	}
	
	
	public ApplicationResponse updateStatus(int applicationId, ApplicationStatus newStatus) {
		
		String email = SecurityUtils.getCurrentUserEmail();
		User currentUser = userRepository.findByEmail(email)
										 .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Application application = applicationRepository.findById(applicationId)
													   .orElseThrow(() -> new ApplicationNotFoundException(applicationId));
		
		Job job = application.getJob();
		
		boolean isAdmin = currentUser.getRole() == Role.ADMIN;
		boolean isOwner = job.getEmployer().getId().equals(currentUser.getId());
		
		if(!isAdmin && !isOwner) {
			
			throw new AccessDeniedException("You do not have permission to update this application");
			
		}
		
		ApplicationStatus currentStatus = application.getStatus();
		
		if(!isValidTransition(currentStatus, newStatus)){
			
			throw new InvalidApplicationStatusException("Cannot change application status from " 
													  + currentStatus
													  + " to " 
													  + newStatus);
			
		}
		
		application.setStatus(newStatus);
		Application savedApplication = applicationRepository.save(application);
		
		return ApplicationMapper.toResponse(savedApplication);
	}
	
}
