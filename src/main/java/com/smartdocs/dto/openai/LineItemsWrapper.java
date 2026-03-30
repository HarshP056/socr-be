package com.smartdocs.dto.openai;

import java.util.List;

import lombok.Data;

@Data
public class LineItemsWrapper {
	
	private List<LineItem> lineItems;

}
