package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class ReadInvoiceLineResponse {

	private Long invoiceId;

	private String info;

	private String discount;

	private String discountType;

	private String cost;

	private List<Long> timeLineIds;

	public ReadInvoiceLineResponse(InvoiceLinesDTO dto) {
		invoiceId = dto.getId();
		info = dto.getInfo();
		discount = dto.getDiscount();
		discountType = dto.getDiscountType();
		cost = dto.getCost();
		timeLineIds = dto.getTimeLine().stream().map(t -> t.getId()).collect(Collectors.toList());
	}
}
