package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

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
		invoiceId = dto.getInvoice().getId();
		info = dto.getInfo();
		if (dto.getInvoice().getDiscount() != null) {
			discount = dto.getInvoice().getDiscount().toString();
		}
		if (dto.getInvoice().getDiscountType() != null) {
			discountType = dto.getInvoice().getDiscountType();
		}
		projectId = dto.getInvoice().getProject().getId();
		cost = GenericUtils.swissRound(dto.getCost());
	}
}
