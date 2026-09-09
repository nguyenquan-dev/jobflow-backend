package com.jobflow.backend.controller;

import com.jobflow.backend.dto.job.JobResponse;
import com.jobflow.backend.service.CustomUserDetailsService;
import com.jobflow.backend.service.JobService;

import com.jobflow.backend.service.JwtService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(JobController.class)
@AutoConfigureMockMvc(addFilters = false)
class JobControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private JobService jobService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Test
    void getJobById_shouldReturn200_whenJobExists() throws Exception {

        JobResponse response = new JobResponse();

        response.setId(1);
        response.setTitle("Java Backend Developer");

        when(jobService.getJobById(1))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/jobs/1")
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title")
                        .value("Java Backend Developer"));

        verify(jobService).getJobById(1);
    }


    @Test
    void deleteJob_shouldReturn204() throws Exception {

        doNothing()
                .when(jobService)
                .deleteJob(1);

        mockMvc.perform(
                        delete("/api/jobs/1")
                )
                .andExpect(status().isNoContent());

        verify(jobService).deleteJob(1);
    }
}
