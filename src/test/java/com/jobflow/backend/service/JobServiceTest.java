package com.jobflow.backend.service;

import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.entity.Job;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.exception.JobNotFoundException;
import com.jobflow.backend.repository.JobRepository;
import com.jobflow.backend.repository.UserRepository;
import com.jobflow.backend.security.SecurityUtils;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class JobServiceTest {

    @Mock
    private JobRepository jobRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private JobService jobService;

    @Test
    void getJobById_shouldReturnJob_whenJobExists(){

        User employer = new User();
        employer.setFullName("Donald Trump");

        Job job = new Job("Java Backend Developer",
                    "Build Rest API",
                      "Ho Chi Minh city",
                              employer);

        Mockito.when(jobRepository.findById(1)).thenReturn(Optional.of(job));

        JobResponse result = jobService.getJobById(1);

        Assertions.assertThat(result).isNotNull();
        Assertions.assertThat(result.getId()).isEqualTo(1);
        Assertions.assertThat(result.getTitle()).isEqualTo("Java Backend Developer");

        Mockito.verify(jobRepository).findById(1);

    }

    @Test
    void getJobById_shouldThrowException_whenJobDoesNotExist() {

        Mockito.when(jobRepository.findById(999))
                .thenReturn(Optional.empty());

        Assertions.assertThatThrownBy(() ->
                jobService.getJobById(999)
        )
                .isInstanceOf(JobNotFoundException.class);

        Mockito.verify(jobRepository)
                .findById(999);
    }

    @Test
    void updateJob_shouldUpdateJob_whenUserIsOwner() {

        User currentUser = new User();
        currentUser.setId(10);
        currentUser.setEmail("john@gmail.com");
        currentUser.setRole(Role.EMPLOYER);

        User employer = new User();
        employer.setId(10);
        employer.setFullName("John");

        Job job = new Job();
        job.setId(1);
        job.setTitle("Old title");
        job.setLocation("Hanoi");
        job.setDescription("Old description");
        job.setEmployer(employer);

        UpdateJobRequest request = new UpdateJobRequest();
        request.setTitle("New title");
        request.setLocation("Ho Chi Minh City");
        request.setDesciption("New description");

        Mockito.when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(currentUser));

        Mockito.when(jobRepository.findById(1))
                .thenReturn(Optional.of(job));

        Mockito.when(jobRepository.save(job))
                .thenReturn(job);

        try (MockedStatic<SecurityUtils> securityUtils =
                     Mockito.mockStatic(SecurityUtils.class)) {

            securityUtils.when(SecurityUtils::getCurrentUserEmail)
                    .thenReturn("john@gmail.com");

            JobResponse result = jobService.updateJob(1, request);

            Assertions.assertThat(job.getTitle()).isEqualTo("New title");

            Assertions.assertThat(job.getLocation()).isEqualTo("Ho Chi Minh City");

            Assertions.assertThat(job.getDescription()).isEqualTo("New description");

            Mockito.verify(jobRepository).save(job);
        }
    }

    @Test
    void updateJob_shouldUpdateJob_whenUserIsAdmin() {

        User admin = new User();
        admin.setId(99);
        admin.setEmail("admin@gmail.com");
        admin.setRole(Role.ADMIN);

        User employer = new User();
        employer.setId(10);
        employer.setFullName("Owner");

        Job job = new Job();
        job.setId(1);
        job.setTitle("Old title");
        job.setLocation("Hanoi");
        job.setDescription("Old description");
        job.setEmployer(employer);

        UpdateJobRequest request = new UpdateJobRequest();
        request.setTitle("New title");
        request.setLocation("Da Nang");
        request.setDesciption("New description");

            Mockito.when(userRepository.findByEmail("admin@gmail.com")).thenReturn(Optional.of(admin));

        Mockito.when(jobRepository.findById(1)).thenReturn(Optional.of(job));

        Mockito.when(jobRepository.save(job)).thenReturn(job);

        try (MockedStatic<SecurityUtils> securityUtils =
                     Mockito.mockStatic(SecurityUtils.class)) {

            securityUtils.when(SecurityUtils::getCurrentUserEmail)
                    .thenReturn("admin@gmail.com");

            JobResponse result = jobService.updateJob(1, request);

            Assertions.assertThat(job.getTitle()).isEqualTo("New title");

            Assertions.assertThat(job.getLocation()).isEqualTo("Da Nang");

            Assertions.assertThat(job.getDescription()).isEqualTo("New description");

            Mockito.verify(jobRepository).save(job);
        }
    }

    @Test
    void deleteJob_shouldDeleteJob_whenUserIsOwner() {

        User employer = new User();
        employer.setId(10);
        employer.setEmail("john@gmail.com");
        employer.setFullName("John");
        employer.setRole(Role.EMPLOYER);

        Job job = new Job();
        job.setId(1);
        job.setTitle("Java Backend Developer");
        job.setEmployer(employer);

        Mockito.when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(employer));

        Mockito.when(jobRepository.findById(1))
                .thenReturn(Optional.of(job));

        try (MockedStatic<SecurityUtils> securityUtils =
                     Mockito.mockStatic(SecurityUtils.class)) {

            securityUtils.when(SecurityUtils::getCurrentUserEmail)
                    .thenReturn("john@gmail.com");

            jobService.deleteJob(1);
        }

        Mockito.verify(jobRepository).delete(job);
    }

}
