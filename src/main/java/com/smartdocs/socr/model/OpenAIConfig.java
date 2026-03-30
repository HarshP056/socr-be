package com.smartdocs.socr.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.socr.model.helper.SystemConstant;
import com.smartdocs.socr.model.helper.SystemSettings;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "systemSettings")
public class OpenAIConfig extends SystemSettings{
	
	@Id
	private String id=SystemConstant.OPEN_API_CONFIG.getValue();
	private String key;
	private String url;
	private String modelName;

}
