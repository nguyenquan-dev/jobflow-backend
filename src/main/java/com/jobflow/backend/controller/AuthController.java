package com.jobflow.backend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jobflow.backend.dto.auth.LoginRequest;
import com.jobflow.backend.dto.auth.LoginResponse;
import com.jobflow.backend.dto.auth.RegisterRequest;
import com.jobflow.backend.dto.auth.UserResponse;
import com.jobflow.backend.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	private final AuthService authService;
	
	public AuthController(AuthService authService) {
		
		this.authService = authService;
		
	}
	
	@PostMapping("/register/candidate")
	@ResponseStatus(HttpStatus.CREATED)
	public UserResponse registerCandidate(@Valid @RequestBody RegisterRequest request) {
		
		return authService.registerCandidate(request);
		
	}

	@PostMapping("/register/employer")
	@ResponseStatus(HttpStatus.CREATED)
	public UserResponse registerEmployer(@Valid @RequestBody RegisterRequest request) {

		return authService.registerEmployer(request);

	}
	
	@PostMapping("/login")
	public LoginResponse login(@Valid @RequestBody LoginRequest request) {
		
		return authService.login(request);
		
	}
	
	@GetMapping("/me")
	public UserResponse getCurrentUser() {
		
		return authService.getCurrentUser();
	}
	
}
