package com.smartdocs.model;

import org.springframework.data.mongodb.core.mapping.Document;

import com.smartdocs.dto.model.RegionDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;


@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document
public class Region {

	@Id
	private String id;
	private String name;
	private String docIdRange;
	
	public Region(RegionDto regionDto) {
		this.name = regionDto.getName();
		this.docIdRange = regionDto.getDocIdRange();
	}
}
