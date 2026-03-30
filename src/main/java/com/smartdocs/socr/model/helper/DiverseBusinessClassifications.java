package com.smartdocs.socr.model.helper;

import java.time.ZonedDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DiverseBusinessClassifications {

	private String categoryCode;
	private String title;
	private ZonedDateTime date;
	private ZonedDateTime expirationDate;

	public DiverseBusinessClassifications(String categoryCode, ZonedDateTime date,ZonedDateTime expirationDate) {
		super();
		this.categoryCode = categoryCode;
		this.date = date;
		this.expirationDate=expirationDate;
	}

}
