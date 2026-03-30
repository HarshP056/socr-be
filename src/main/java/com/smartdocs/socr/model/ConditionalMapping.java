package com.smartdocs.socr.model;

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
@Document(collection = "conditionalMapping")
public class ConditionalMapping {

	@Id
	private String id;
	private String logicalSystem;
	
	private String taxCode;
	private String description;
	private String erpCode;
	private String erpDescription;
	private String generalLedger;
	
	public String toString() {
		return "ConditionalMapping [id=" + id + ", logicalSystem=" + logicalSystem + ", taxCode=" + taxCode
				+ ", description=" + description + ", erpCode=" + erpCode + ", erpDescription=" + erpDescription
				+ ", generalLedger=" + generalLedger + "]";
	}
	
}
