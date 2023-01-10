package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class CreateInvoiceRequest {

	private Long projectId;

	private Long docTypeId;

	private Float discount;

	private String discountType;

	private Long paymentTermsId;

	private Date documentDate;

	private Date expiryDate;

	private Date paymentDate;

	private String object;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

	private Boolean isPaid;

	private String footerNotes;

	private String internalNotes;
}