package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class InvoiceLineResponse {

	private Long id;

	private String info;

	private String discount;

	private Float cost;

	private String discountType;

	private Long projectId;

	private Long invoiceId;

	public InvoiceLineResponse(InvoiceLinesDTO dto) {

		id = dto.getId();
		invoiceId = dto.getInvoice().getId();
		info = dto.getInfo();
		discountType = dto.getInvoice().getDiscountType();
		discount = dto.getInvoice().getDiscount().toString();
		projectId = dto.getInvoice().getProject().getId();
		cost = dto.getCost();
	}
}
