package com.smartdocs.dto.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OAuthClientConfigDetailDto {
	
	private String name;
	private String clientId;
	private String type;

}
