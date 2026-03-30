package com.smartdocs.socr.model.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BankAccount {

	private String bnk_name;
	private String bnk_address;
	private String bnk_acc_no;
	private String bnk_cntry_key;
	private String bnk_routing_no;
	
	public BankAccount(String bnk_acc_no, String bnk_cntry_key) {
		super();
		this.bnk_acc_no = bnk_acc_no;
		this.bnk_cntry_key = bnk_cntry_key;
	}

}
