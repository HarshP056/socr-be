package com.smartdocs.socr.model.helper;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OpenAiLineItemDetermineConfig {
	
	private String modelName;
	private String responseFormat;
	private String openAiKey;
	private double temperature;
	private List<String> instructionList;
	private List<String> contentDetails;
	private List<String> responseFormatDetails;
	

}
