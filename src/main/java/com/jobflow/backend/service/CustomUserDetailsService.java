package com.jobflow.backend.service;

import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jobflow.backend.entity.User;
import com.jobflow.backend.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	private final UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository) {
		
		this.userRepository = userRepository;
		
	}

	@Override
	@NonNull
	public UserDetails loadUserByUsername(@NonNull String email) throws UsernameNotFoundException {
		
		User user = userRepository.findByEmail(email)
								  .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		
		return org.springframework.security.core.userdetails.User
			   .withUsername(user.getEmail())
			   .password(user.getPassword())
			   .roles(user.getRole().name())
			   .build();
	}
	
	

}
