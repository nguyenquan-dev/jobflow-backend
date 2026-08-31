package com.jobflow.backend.dto.auth;

import com.jobflow.backend.entity.Role;
import com.jobflow.backend.entity.User;

public class UserResponse {
	
	private Integer id;
	private String email;
	private String fullName;
	private Role role;
	
	public UserResponse(User user) {
	
		this.id = user.getId();
		this.email = user.getEmail();
		this.fullName = user.getFullName();
		this.role = user.getRole();
		
	}
	
	public Integer getId() {
		return id;
	}

	public String getEmail() {
		return email;
	}

	public String getFullName() {
		return fullName;
	}

	public Role getRole() {
		return role;
	}

}
