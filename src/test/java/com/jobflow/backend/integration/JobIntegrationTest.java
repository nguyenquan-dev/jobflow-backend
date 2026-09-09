package com.jobflow.backend.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobflow.backend.dto.job.CreateJobRequest;
import com.jobflow.backend.dto.job.UpdateJobRequest;
import com.jobflow.backend.entity.Job;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.repository.JobRepository;
import com.jobflow.backend.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;


@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
class JobIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ObjectMapper objectMapper;


    private User employer;


    @BeforeEach
    void setUp() {

        SecurityContextHolder.clearContext();

        jobRepository.deleteAll();
        userRepository.deleteAll();

        employer = new User(
                null,
                "employer@test.com",
                "password",
                "Test Employer",
                Role.EMPLOYER
        );

        employer = userRepository.save(employer);

        authenticateAs(employer.getEmail());
    }


    private void authenticateAs(String email) {

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        null
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);
    }


    @Test
    void createJob_shouldReturn200_andSaveToDatabase() throws Exception {

        CreateJobRequest request = new CreateJobRequest();

        request.setTitle("Java Backend Developer");
        request.setLocation("Ho Chi Minh City");
        request.setDescription("Spring Boot developer");


        mockMvc.perform(
                        post("/api/jobs")
                                .contentType("application/json")
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                        .value("Java Backend Developer"))
                .andExpect(jsonPath("$.location")
                        .value("Ho Chi Minh City"));


        assertEquals(1, jobRepository.count());

        Job savedJob = jobRepository.findAll()
                .get(0);

        assertEquals("Java Backend Developer", savedJob.getTitle());
        assertEquals("Ho Chi Minh City", savedJob.getLocation());
        assertEquals("Spring Boot developer", savedJob.getDescription());

        assertEquals(
                employer.getId(),
                savedJob.getEmployer().getId()
        );
    }


    @Test
    void getJobById_shouldReturn200_whenJobExists() throws Exception {

        Job job = new Job(
                "Backend Developer",
                "Spring Boot",
                "Ha Noi",
                employer
        );

        job = jobRepository.save(job);


        mockMvc.perform(
                        get("/api/jobs/" + job.getId())
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id")
                        .value(job.getId()))
                .andExpect(jsonPath("$.title")
                        .value("Backend Developer"))
                .andExpect(jsonPath("$.location")
                        .value("Ha Noi"));
    }


    @Test
    void getJobById_shouldReturn404_whenJobDoesNotExist()
            throws Exception {

        mockMvc.perform(
                        get("/api/jobs/999999")
                )
                .andExpect(status().isNotFound());
    }


    @Test
    void getJobs_shouldReturnPagedJobs() throws Exception {

        jobRepository.save(
                new Job(
                        "Java Developer",
                        "Java Spring Boot",
                        "Ho Chi Minh City",
                        employer
                )
        );

        jobRepository.save(
                new Job(
                        "Frontend Developer",
                        "React Developer",
                        "Ha Noi",
                        employer
                )
        );


        mockMvc.perform(
                        get("/api/jobs")
                                .param("page", "0")
                                .param("size", "10")
                                .param("sortBy", "id")
                                .param("direction", "desc")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()")
                        .value(2))
                .andExpect(jsonPath("$.totalElements")
                        .value(2))
                .andExpect(jsonPath("$.size")
                        .value(10))
                .andExpect(jsonPath("$.number")
                        .value(0));
    }


    @Test
    void searchJobs_shouldReturnMatchingJobs() throws Exception {

        jobRepository.save(
                new Job(
                        "Java Backend Developer",
                        "Spring Boot developer",
                        "Ho Chi Minh City",
                        employer
                )
        );

        jobRepository.save(
                new Job(
                        "Frontend Developer",
                        "React developer",
                        "Ha Noi",
                        employer
                )
        );


        mockMvc.perform(
                        get("/api/jobs")
                                .param("keyword", "Java")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()")
                        .value(1))
                .andExpect(jsonPath("$.content[0].title")
                        .value("Java Backend Developer"));
    }


    @Test
    void updateJob_shouldReturn200_andUpdateDatabase()
            throws Exception {

        Job job = new Job(
                "Old Title",
                "Old Description",
                "Ha Noi",
                employer
        );

        job = jobRepository.save(job);


        UpdateJobRequest request = new UpdateJobRequest();

        request.setTitle("New Title");
        request.setLocation("Da Nang");
        request.setDesciption("New Description");


        mockMvc.perform(
                        put("/api/jobs/" + job.getId())
                                .contentType("application/json")
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                        .value("New Title"))
                .andExpect(jsonPath("$.location")
                        .value("Da Nang"));


        Job updatedJob = jobRepository
                .findById(job.getId())
                .orElseThrow();

        assertEquals("New Title", updatedJob.getTitle());
        assertEquals("Da Nang", updatedJob.getLocation());
        assertEquals(
                "New Description",
                updatedJob.getDescription()
        );
    }


    @Test
    void deleteJob_shouldReturn204_andDeleteFromDatabase()
            throws Exception {

        Job job = new Job(
                "Backend Developer",
                "Spring Boot",
                "Ho Chi Minh City",
                employer
        );

        job = jobRepository.save(job);

        Integer jobId = job.getId();


        mockMvc.perform(
                        delete("/api/jobs/" + jobId)
                )
                .andExpect(status().isNoContent());


        assertFalse(
                jobRepository.findById(jobId).isPresent()
        );
    }


    @Test
    void getMyJobs_shouldReturnOnlyCurrentEmployerJobs()
            throws Exception {

        User anotherEmployer = userRepository.save(
                new User(
                        null,
                        "another@test.com",
                        "password",
                        "Another Employer",
                        Role.EMPLOYER
                )
        );


        jobRepository.save(
                new Job(
                        "My Java Job",
                        "Java",
                        "HCM",
                        employer
                )
        );

        jobRepository.save(
                new Job(
                        "Another Job",
                        "React",
                        "Ha Noi",
                        anotherEmployer
                )
        );


        mockMvc.perform(
                        get("/api/jobs/my")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()")
                        .value(1))
                .andExpect(jsonPath("$.content[0].title")
                        .value("My Java Job"));
    }


    @Test
    void createJob_shouldReturn400_whenTitleIsBlank()
            throws Exception {

        CreateJobRequest request = new CreateJobRequest();

        request.setTitle("");
        request.setLocation("Ho Chi Minh City");
        request.setDescription("Spring Boot developer");


        mockMvc.perform(
                        post("/api/jobs")
                                .contentType("application/json")
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isBadRequest());


        assertEquals(0, jobRepository.count());
    }
}
