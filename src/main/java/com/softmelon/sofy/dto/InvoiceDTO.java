package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class InvoiceDTO extends AuditDTO {

	private Long id;

	private ProjectDTO project;

	private String UId;

	private DocumentTypeDTO docType;

	private PaymentTermsDTO paymentTerms;

	private String discountType;

	private Float discount;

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

	private Float totalInvoiced;

}