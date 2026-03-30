package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.MetaDataConfigDto;
import com.smartdocs.model.helper.MetaDataMapping;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import org.springframework.data.annotation.Id;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(value = "metaDataConfig")
public class MetaDataConfig {
	
	@Id
	private String id;
	private String name;
	private String language;	
	private List<MetaDataMapping> items;
	
	public MetaDataConfig(MetaDataConfigDto dto) {
		this.name = dto.getName();
		this.language = dto.getLanguage();
		this.items = dto.getItems();
	}

}
