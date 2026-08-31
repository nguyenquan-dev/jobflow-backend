package com.jobflow.backend.service;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.jobflow.backend.dto.job.CreateJobRequest;
import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.entity.Job;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.exception.JobNotFoundException;
import com.jobflow.backend.mapper.JobMapper;
import com.jobflow.backend.repository.JobRepository;
import com.jobflow.backend.repository.UserRepository;
import com.jobflow.backend.security.SecurityUtils;

@Service
public class JobService {
		
	private final JobRepository jobRepository;
	private final UserRepository userRepository;
	
	public JobService(JobRepository jobRepository, UserRepository userRepository) {
		
		this.jobRepository = jobRepository;
		this.userRepository = userRepository;
		
	}
	
	private String normalize(String value) {
		return (value == null || value.isBlank()) ?  "" : value.strip();
	}
	
	private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "title", "location");
	private static final Set<String> ALLOWED_SORT_DIRECTIONS = Set.of("desc", "asc");
	
	public Page<JobResponse> searchJobs(String keyword, String location, int page
									    , int size, String sortBy, String direction){
		
		String normalizedKeyword = normalize(keyword);
		String normalizedLocation = normalize(location);
		
		if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
			
		    sortBy = "id";
		}
		
		if(!ALLOWED_SORT_DIRECTIONS.contains(direction)) {
			
			direction = "desc";
		}

		
		Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
		Sort sort = Sort.by(sortDirection, sortBy);
		
		Pageable pageable = PageRequest.of(page, size, sort);
		
		return jobRepository.search(normalizedKeyword, normalizedLocation, pageable)
							.map(JobMapper::toResponse);
	}
	
	public JobResponse getJobById(Integer jobId){
		
		return jobRepository.findById(jobId)
							.map(JobMapper::toResponse)
				            .orElseThrow(() -> new JobNotFoundException(jobId));
		
	}
	
	public JobResponse createJob(CreateJobRequest request) {
		
		String email = SecurityUtils.getCurrentUserEmail();
		User employer = userRepository.findByEmail(email)
									  .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Job job = new Job();
		job.setTitle(request.getTitle());
		job.setLocation(request.getLocation());
		job.setEmployer(employer);
		Job savedJob = jobRepository.save(job);
		
		return JobMapper.toResponse(savedJob);
		
	}
	
	public JobResponse updateJob(int jobId, UpdateJobRequest request) {
		
		String email = SecurityUtils.getCurrentUserEmail();
		
		User currentUser = userRepository.findByEmail(email)
										 .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobNotFoundException(jobId));
		
		boolean isAdmin = currentUser.getRole() == Role.ADMIN;
		boolean isOwner = job.getEmployer().getId().equals(currentUser.getId());
		
		if(!isAdmin && !isOwner) {
			
			throw new AccessDeniedException("You do not have permission to update this job");
			
		}
		
		job.setTitle(request.getTitle());
		job.setLocation(request.getLocation());
		
		Job savedJob = jobRepository.save(job);
		
		return JobMapper.toResponse(savedJob);
		
	}
	
	public void deleteJob(int jobId) {
		
		String email = SecurityUtils.getCurrentUserEmail();
		
		User currentUser = userRepository.findByEmail(email)
										.orElseThrow(() -> new IllegalArgumentException("Authenticated user not found"));
		
		Job job = jobRepository.findById(jobId).orElseThrow( () -> new JobNotFoundException(jobId));
	
		boolean isAdmin = currentUser.getRole() == Role.ADMIN;
		boolean isOwner = job.getEmployer().getId().equals(currentUser.getId());
		
		if(!isAdmin && !isOwner) {
			 
			throw new AccessDeniedException("You do not have permission to delete this job");
			
		}
		
		jobRepository.delete(job);
		
	}
	
}
