package com.jobflow.backend.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jobflow.backend.entity.Job;


public interface JobRepository extends JpaRepository<Job, Integer> {

	Page<Job> findByEmployerId(Integer employerId, Pageable pageable);

	@Query("""
		SELECT j
		FROM Job j
		WHERE 
			(
				:keyword = '' OR
				LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR
				LOWER(j.location) LIKE LOWER(CONCAT('%', :keyword, '%')) 
			)
			AND
			(
				:location = '' OR
				LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))
			)
	""")
	Page<Job> search(@Param("keyword") String keyword, @Param("location") String location, Pageable pageable);
	
}
