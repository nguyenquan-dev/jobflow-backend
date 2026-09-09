package com.jobflow.backend.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jobflow.backend.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {

	boolean existsByCandidateIdAndJobId(Integer candidateId, Integer jobId);
	
	List<Application> findByCandidateId(Integer candidateId);
	
	List<Application> findByJobId(Integer jobId);
	
	Optional<Application> findByIdAndCandidateId(Integer id, Integer candidateId);

	Page<Application> findByJobEmployerId(Integer employerId, Pageable pageable);


}
