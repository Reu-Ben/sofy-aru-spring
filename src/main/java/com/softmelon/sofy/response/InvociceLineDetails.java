package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class InvociceLineDetails {

	private Long id;

	private String info;

	private Long invoiceId;

	private Float cost;

	public InvociceLineDetails(InvoiceLinesDTO line) {
		if (line != null) {
			id = line.getId();
			info = line.getInfo();
			cost = line.getCost();
			invoiceId = line.getInvoice().getId();
		}
	}

}
