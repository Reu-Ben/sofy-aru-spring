package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class InvoiceLineResponse {

	private Long id;

	private String info;

	private String discount;

	private String cost;

	private String discountType;

	private Long projectId;
	
	private Long invoiceId;

	public InvoiceLineResponse(InvoiceLinesDTO dto) {
		id = dto.getId();
		invoiceId= dto.getInvoice().getId();
		info = dto.getInfo();
		projectId = dto.getInvoice().getProject().getId();
		discount = dto.getDiscount();
		cost = dto.getCost();
		discountType = dto.getDiscountType();
	}
}
