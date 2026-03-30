package com.smartdocs.dto.model;

import java.util.List;

import lombok.Data;

@Data
public class UserDto {

	private String email;
	private String firstName;
	private String lastName;
	private String password;
	private String role;
	private int invalidPasswordAttempts;
	private List<String> channel;
	private List<String> ocrProject;
	
}
