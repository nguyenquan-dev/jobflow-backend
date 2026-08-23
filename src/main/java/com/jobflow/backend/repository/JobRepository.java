package com.jobflow.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobflow.backend.entity.Job;


public interface JobRepository extends JpaRepository<Job, Integer> {

	List<Job> findByEmployerId(Integer jobId);
	
}
