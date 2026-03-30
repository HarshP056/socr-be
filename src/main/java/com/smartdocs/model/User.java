package com.smartdocs.model;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document
public class User implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final String ROLE_SUPER_ADMIN = "SuperAdmin";
	public static final String ROLE_SYSTEM_ADMIN = "SystemAdmin";
	public static final String ROLE_BUSINESS_ADMIN = "BusinessAdmin";
	public static final String ROLE_COMPANY_USER = "CompanyUser";

	@Id
	private String id;

	private String email;

	private String firstName;
	private String lastName;
	private String password;

	private String role;
	private int invalidPasswordAttempts;
	private String accessToken;
	private List<String> channel;
	private List<String> ocrProject;
	
	public void addInvalidPasswordAttempt() {
		invalidPasswordAttempts=invalidPasswordAttempts+1;
	}
}
