package com.jobflow.backend.dto.auth;

import com.jobflow.backend.entity.User;

public class LoginResponse {
	
	private String accessToken;
	private UserResponse userResponse;
	
	public LoginResponse(String accessToken, User user) {
		
		this.accessToken = accessToken;
		this.userResponse = new UserResponse(user);
		
	}

	public String getAccessToken() {
		return accessToken;
	}

	public UserResponse getUser() {
		return userResponse;
	}	
	
}
