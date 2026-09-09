package com.jobflow.backend.repository;

import com.jobflow.backend.entity.Job;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.entity.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class JobRepositoryTest {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    private User employer1;
    private User employer2;

    @BeforeEach
    void setUp() {

        employer1 = new User();
        employer1.setFullName("John");
        employer1.setEmail("john@gmail.com");
        employer1.setPassword("password123");
        employer1.setRole(Role.EMPLOYER);


        employer2 = new User();
        employer2.setFullName("David");
        employer2.setEmail("david@gmail.com");
        employer2.setPassword("password123");
        employer2.setRole(Role.EMPLOYER);

        employer1 = userRepository.save(employer1);
        employer2 = userRepository.save(employer2);

        Job job1 = new Job(
                "Java Backend Developer",
                "Build REST API",
                "Ho Chi Minh City",
                employer1
        );

        Job job2 = new Job(
                "Frontend Developer",
                "Build React application",
                "Hanoi",
                employer1
        );

        Job job3 = new Job(
                "Java Developer",
                "Spring Boot Developer",
                "Da Nang",
                employer2
        );

        jobRepository.save(job1);
        jobRepository.save(job2);
        jobRepository.save(job3);
    }

    @Test
    void findByEmployerId_shouldReturnJobsOfEmployer() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.findByEmployerId(
                        employer1.getId(),
                        pageable
                );

        assertThat(result).isNotNull();
        assertThat(result.getContent()).hasSize(2);

        assertThat(result.getContent())
                .extracting(Job::getTitle)
                .containsExactlyInAnyOrder(
                        "Java Backend Developer",
                        "Frontend Developer"
                );
    }

    @Test
    void findByEmployerId_shouldReturnEmpty_whenEmployerHasNoJobs() {

        User employer3 = new User();
        employer3.setFullName("Michael");
        employer3.setEmail("michael@gmail.com");
        employer3.setPassword("password123");
        employer3.setRole(Role.EMPLOYER);

        employer3 = userRepository.save(employer3);

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.findByEmployerId(
                        employer3.getId(),
                        pageable
                );

        assertThat(result).isNotNull();
        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void search_shouldFindJobsByTitle() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.search(
                        "Java",
                        "",
                        pageable
                );

        assertThat(result.getContent()).hasSize(2);

        assertThat(result.getContent())
                .extracting(Job::getTitle)
                .containsExactlyInAnyOrder(
                        "Java Backend Developer",
                        "Java Developer"
                );
    }

    @Test
    void search_shouldFindJobsByLocation() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.search(
                        "",
                        "Hanoi",
                        pageable
                );

        assertThat(result.getContent()).hasSize(1);

        assertThat(result.getContent().get(0).getTitle())
                .isEqualTo("Frontend Developer");
    }

    @Test
    void search_shouldFilterByKeywordAndLocation() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.search(
                        "Java",
                        "Da Nang",
                        pageable
                );

        assertThat(result.getContent()).hasSize(1);

        assertThat(result.getContent().get(0).getTitle())
                .isEqualTo("Java Developer");
    }

    @Test
    void search_shouldReturnAllJobs_whenKeywordAndLocationAreEmpty() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.search(
                        "",
                        "",
                        pageable
                );

        assertThat(result.getContent()).hasSize(3);
    }

    @Test
    void search_shouldBeCaseInsensitive() {

        Pageable pageable = PageRequest.of(0, 10);

        Page<Job> result =
                jobRepository.search(
                        "JAVA",
                        "",
                        pageable
                );

        assertThat(result.getContent()).hasSize(2);
    }

    @Test
    void search_shouldSupportPagination() {

        Pageable pageable = PageRequest.of(0, 2);

        Page<Job> result =
                jobRepository.search(
                        "",
                        "",
                        pageable
                );

        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getTotalElements()).isEqualTo(3);
        assertThat(result.getTotalPages()).isEqualTo(2);
    }

}
