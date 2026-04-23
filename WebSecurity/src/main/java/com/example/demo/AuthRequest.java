package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class AuthRequest {

	private String username;
	private String password;
	
	public AuthRequest(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	
	public AuthRequest() {
		System.out.println("Default");
	}
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}
