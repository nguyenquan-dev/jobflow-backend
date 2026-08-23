package com.jobflow.backend.mapper;

import org.springframework.stereotype.Component;

import com.jobflow.backend.dto.application.ApplicationResponse;
import com.jobflow.backend.entity.Application;

@Component
public class ApplicationMapper {
	
	public static ApplicationResponse toResponse(Application application) {
		
		return new ApplicationResponse(application.getId()
									  ,application.getJob().getId()
									  ,application.getJob().getTitle()
									  ,application.getCandidate().getId()
									  ,application.getCandidate().getFullName()
									  ,application.getStatus()
									  ,application.getAppliedAt());
				
	}
	
}
