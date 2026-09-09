package com.jobflow.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobflow.backend.dto.auth.LoginRequest;
import com.jobflow.backend.dto.auth.LoginResponse;
import com.jobflow.backend.dto.auth.RegisterRequest;
import com.jobflow.backend.dto.auth.UserResponse;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.repository.UserRepository;
import com.jobflow.backend.security.SecurityUtils;

@Service
public class AuthService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	
	public AuthService(UserRepository userRepository
					  , PasswordEncoder passwordEncoder
					  , JwtService jwtService) {
		
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
		
	}

	public UserResponse registerCandidate(RegisterRequest request) {
		return register(request, Role.CANDIDATE);
	}

	public UserResponse registerEmployer(RegisterRequest request) {
		return register(request, Role.EMPLOYER);
	}

	public  UserResponse register(RegisterRequest request, Role role) {

		if(userRepository.existsByEmail(request.getEmail())) {

			throw new IllegalArgumentException("Email is already registered");

		}

		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setFullName(request.getFullName());
		user.setRole(role);

		User savedUser = userRepository.save(user);

		return new UserResponse(savedUser);
	}

	public LoginResponse login(LoginRequest request) {
		
		User user = userRepository.findByEmail(request.getEmail())
								  .orElseThrow(
									    () -> new IllegalArgumentException("Invalid email or password"));
		
		boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());
		
		if(!passwordMatches) {
			throw new IllegalArgumentException("Invalid email or password");
		}
		
		String token = jwtService.generateToken(user);
		
		return new LoginResponse(token, user);
		
	}
	
	public UserResponse getCurrentUser() {
		String email = SecurityUtils.getCurrentUserEmail();
		User user = userRepository.findByEmail(email)
								  .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
		
		return new UserResponse(user);
	}
	
}	
