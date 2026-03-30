package com.smartdocs.s1.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "GLAccount")
public class GLAccount {

		@Id
		private String id;
		private String accountNo;
		private String title;
		private String description;
		private String logicalSystem;
		private String clientId;
		private String companyCode;
		private boolean aiEnable;
		private String aiDescription;
		private String status;
	
}
