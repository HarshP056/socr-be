package com.smartdocs.socr.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Barcodes {

	private List<Data> data;
	private boolean found;

}
