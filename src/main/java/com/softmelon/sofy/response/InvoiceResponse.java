package com.softmelon.sofy.response;

import java.util.Arrays;
import java.util.List;

import com.softmelon.sofy.dto.InvoiceDTO;

import lombok.Data;

@Data
public class InvoiceResponse {

	private List<ListOfProjectsResponse> projectId;

	private List<DocumentTypeResponse> docTypeId;

	private List<PaymentTermsResponse> paymentTermsId;

	private String documentDate;

	private String expiryDate;

	private String paymentDate;

	private String object;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

	private Boolean isPaid;

	private String footerNotes;

	private String discountType;

	private String discount;

	private String internalNotes;

	private List<InvoiceLineResponse> lines;

	public InvoiceResponse(InvoiceDTO dto, List<InvoiceLineResponse> lines) {

		projectId = Arrays.asList(new ListOfProjectsResponse(dto.getProject()));
		docTypeId = Arrays.asList(new DocumentTypeResponse(dto.getDocType()));
		paymentTermsId = Arrays.asList(new PaymentTermsResponse(dto.getPaymentTerms()));
		documentDate = dto.getDocumentDate().toString().substring(0, 10);
		expiryDate = dto.getExpiryDate().toString().substring(0, 10);
		paymentDate = dto.getPaymentDate().toString().substring(0, 10);
		this.lines = lines;
		object = dto.getObject();
		iva7_percent = dto.getIva7_percent();
		clientReferee = dto.getClientReferee();
		intermediateClient = dto.getIntermediateClient();
		isPaid = dto.getIsPaid();
		footerNotes = dto.getFooterNotes();
		internalNotes = dto.getInternalNotes();
		discountType = dto.getDiscountType();
		discount = dto.getDiscount().toString();
	}
}
