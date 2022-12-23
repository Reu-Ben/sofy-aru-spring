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

	private Float cost;

	private List<Long> timeLineIds;

	private List<TimeLineCardsResponse> timeLines;

	public ReadInvoiceLineResponse(InvoiceLinesDTO dto) {
		invoiceId = dto.getId();
		info = dto.getInfo();
		discount = dto.getDiscount();
		discountType = dto.getDiscountType();
		cost = dto.getCost();
		timeLineIds = dto.getTimeLine().stream().map(t -> t.getId()).collect(Collectors.toList());
		timeLines = dto.getTimeLine().stream().map(t -> new TimeLineCardsResponse(t, null))
				.collect(Collectors.toList());
	}
}
