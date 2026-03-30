package com.smartdocs.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.AdminEmailConfigDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
public class AdminEmailConfig {
	
	public static final String ADMIN_EMAIL = "ADMIN_EMAIL";
	
	@Id
	private String id;
	private String username;
	private String password;
	
	public AdminEmailConfig(AdminEmailConfigDto dto) {
		this.username = dto.getUsername();
		this.password = dto.getPassword();
	}

}
