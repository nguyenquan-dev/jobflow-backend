package com.jobflow.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobflow.backend.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

}
