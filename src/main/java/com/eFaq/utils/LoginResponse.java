package com.eFaq.utils;

import java.util.List;

import com.eFaq.entity.Menu;
import com.eFaq.entity.User;

public class LoginResponse {
	private String message;
	private User user;
	private String token;

	public LoginResponse(String message, User user) {
		this.message = message;
		this.user = user;
	}

	// Getters and setters
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}



	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

}
