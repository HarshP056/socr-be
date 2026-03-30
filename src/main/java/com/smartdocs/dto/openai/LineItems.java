package com.smartdocs.dto.openai;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LineItems {

	@JsonProperty("amount")
	private String amount;

	@JsonProperty("description")
	private String description;

	@JsonProperty("quantity")
	private String quantity;

	@JsonProperty("unit")
	private String unit;

	@JsonProperty("unitPrice")
	private String unitPrice;

	@JsonProperty("po_item")
	private String poItem;

	@JsonProperty("po_no")
	private String poNo;

	@JsonProperty("gr_no")
	private String grNo;

	@JsonProperty("gr_line")
	private String grLine;

	@Override
	public String toString() {
		return "LineItems [amount=" + amount + ", description=" + description + ", quantity=" + quantity + ", unit="
				+ unit + ", unitPrice=" + unitPrice + ", poItem=" + poItem + ", poNo=" + poNo + ", grNo=" + grNo + ", grLine=" + grLine + "]";
	}

	



}
