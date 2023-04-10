package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.softmelon.sofy.dto.InvoiceDTO;

import lombok.Data;

@Data
public class InvoiceResponse {

	private List<ListOfProjectsResponse> projectId = new ArrayList<>();

	private List<DocumentTypeResponse> docTypeId = new ArrayList<>();

	private List<PaymentTermsResponse> paymentTermsId = new ArrayList<>();

	private String documentDate;

	private String expiryDate;

	private String paymentDate;

	private String object;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

	private Boolean isPaid;

	private String footerNotes;

	private String uId;

	private String dType;

	private String discountValue;

	private String internalNotes;

	private List<InvoiceLineResponse> lines;

	private List<ReadProjectTimeLineResponse> timeLines;

	private String invoiceUniqueId;

	private Long id;

	public InvoiceResponse(InvoiceDTO dto, List<InvoiceLineResponse> lines,
			List<ReadProjectTimeLineResponse> timeLines) {

		id = dto.getId();
		projectId = Arrays.asList(new ListOfProjectsResponse(dto.getProject()));
		docTypeId = Arrays.asList(new DocumentTypeResponse(dto.getDocType()));

		this.timeLines = timeLines;

		if (dto.getPaymentTerms() != null) {
			paymentTermsId = Arrays.asList(new PaymentTermsResponse(dto.getPaymentTerms()));

		}
		if (dto.getDocumentDate() != null) {
			documentDate = dto.getDocumentDate().toString().substring(0, 10);

		}

		if (dto.getExpiryDate() != null) {
			expiryDate = dto.getExpiryDate().toString().substring(0, 10);

		}

		if (dto.getPaymentDate() != null) {
			paymentDate = dto.getPaymentDate().toString().substring(0, 10);

		}
		this.lines = lines;
		uId = dto.getUId();
		object = dto.getObject();
		iva7_percent = dto.getIva7_percent();
		clientReferee = dto.getClientReferee();
		intermediateClient = dto.getIntermediateClient();
		isPaid = dto.getIsPaid();
		footerNotes = dto.getFooterNotes();
		internalNotes = dto.getInternalNotes();
		if (dto.getDiscountType() != null) {
			dType = dto.getDiscountType();

		}
		if (dto.getDiscount() != null) {
			discountValue = dto.getDiscount().toString();

		}
		invoiceUniqueId = dto.getUId();
	}

}
