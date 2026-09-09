package com.jobflow.backend.mapper;

import org.springframework.stereotype.Component;

import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.entity.Job;

@Component
public class JobMapper {

	public static JobResponse toResponse(Job job) {
		
		return new JobResponse(job.getId()
							  ,job.getTitle()
				              ,job.getDescription()
							  ,job.getLocation()
							  ,job.getEmployer().getFullName());
		
	}
	
}
