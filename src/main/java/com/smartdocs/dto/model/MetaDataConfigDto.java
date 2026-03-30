package com.smartdocs.dto.model;

import java.util.List;

import com.smartdocs.model.helper.MetaDataMapping;

import lombok.Data;

@Data
public class MetaDataConfigDto {

	private String name;
	private String language;
	private List<MetaDataMapping> items;

}
