package com.smartdocs.socr.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "openAIPrompts")
public class OpenAiPromptConfig {
	
	@Id
	private String promptName;
	
	private String modelName;
	private double temperature;
	private String responseFormat;
	private List<String> instructionList;
	private List<String> contextDetails;
	private List<String> responseInstruction;

}
