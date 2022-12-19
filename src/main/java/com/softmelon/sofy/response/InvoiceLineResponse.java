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

	public InvoiceLineResponse(InvoiceLinesDTO dto) {
		id = dto.getId();
		info = dto.getInfo();
		discount = dto.getDiscount();
		cost = dto.getCost();
		discountType = dto.getDiscountType();
	}
}
