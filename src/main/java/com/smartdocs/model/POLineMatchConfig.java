package com.smartdocs.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class POLineMatchConfig {

	private boolean amount;
	private boolean description;
	private boolean quantity;
	private boolean unit;
	private boolean unitPrice;
	
}
