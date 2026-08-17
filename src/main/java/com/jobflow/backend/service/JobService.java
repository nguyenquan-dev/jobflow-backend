package com.jobflow.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jobflow.backend.dto.job.CreateJobRequest;
import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.entity.Job;
import com.jobflow.backend.exception.JobNotFoundException;
import com.jobflow.backend.mapper.JobMapper;
import com.jobflow.backend.repository.JobRepository;

@Service
public class JobService {
		
	private final JobRepository jobRepository;
	
	public JobService(JobRepository jobRepository) {
		this.jobRepository = jobRepository;
	}
	
	public List<JobResponse> getAllJobs(){
		return jobRepository.findAll()
				            .stream()
				            .map(JobMapper::toResponse)
				            .toList();
	}
	
	public JobResponse getJobById(Integer id){
		return jobRepository.findById(id)
							.map(JobMapper::toResponse)
				            .orElseThrow(() -> new JobNotFoundException(id));
	}
	
	public JobResponse createJob(CreateJobRequest request) {
		
		Job job = new Job(null
				         ,request.getTitle()
				         ,request.getLocation());
		
		Job savedJob = jobRepository.save(job);
		
		return JobMapper.toResponse(savedJob);
	}
	
	public JobResponse updateJob(int id, UpdateJobRequest request) {
		
		Job job = jobRepository.findById(id).orElseThrow(() -> new JobNotFoundException(id));
		
		job.setTitle(request.getTitle());
		job.setLocation(request.getLocation());
		
		Job savedJob = jobRepository.save(job);
		
		return JobMapper.toResponse(savedJob);
	}
	
	public void deleteJob(int id) {
		
		Job job = jobRepository.findById(id).orElseThrow( () -> new JobNotFoundException(id));
		jobRepository.delete(job);
		
	}
	
}
