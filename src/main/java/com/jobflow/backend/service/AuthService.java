package com.jobflow.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobflow.backend.dto.auth.LoginRequest;
import com.jobflow.backend.dto.auth.LoginResponse;
import com.jobflow.backend.dto.auth.RegisterRequest;
import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;
import com.jobflow.backend.repository.UserRepository;

@Service
public class AuthService {

	private final UserRepository userReopository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	
	public AuthService(UserRepository userRepository
					  , PasswordEncoder passwordEncoder
					  , JwtService jwtService) {
		
		this.userReopository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtService = jwtService;
		
	}
	
	public User register(RegisterRequest request) {
		
		if(userReopository.existsByEmail(request.getEmail())) {
		
			throw new IllegalArgumentException("Email is already registered");
			
		}
		
		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setFullName(request.getFullName());
		user.setRole(Role.CANDIDATE);
		
		return userReopository.save(user);
	}
	
	public LoginResponse login(LoginRequest request) {
		
		User user = userReopository.findByEmail(request.getEmail())
								   .orElseThrow(
									    () -> new IllegalArgumentException("Invalid email or password"));
		
		boolean passwordMatches = passwordEncoder.matches(request.getPassword(), user.getPassword());
		
		if(!passwordMatches) {
			throw new IllegalArgumentException("Invalid email or password");
		}
		
		String token = jwtService.generateToken(user);
		
		return new LoginResponse(token);
		
	}
	
}	
