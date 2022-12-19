package com.softmelon.sofy.request;

import java.util.List;

import lombok.Data;

@Data
public class CreateInvoiceLineRequest {

	private Long invoiceId;

	private String info;

	private String discount;

	private String discountType;

	private String cost;

	private List<Long> timeLineIds;
}
 
