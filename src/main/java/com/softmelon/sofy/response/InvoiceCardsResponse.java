package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;

import lombok.Data;

@Data
public class InvoiceCardsResponse {

	private Long id;

	private String projectName;

	private String docType;

	private String paymentTerms;

	private String documentDate;

	private String expiryDate;

	private String paymentDate;

	private String uniqueId;

	private String object;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

	private Boolean isPaid;

	private String projectCode;

	private String footerNotes;

	private Long projectId;

	private String internalNotes;

	private List<InvoiceLineResponse> lines;

	public InvoiceCardsResponse(InvoiceDTO dto) {
		id = dto.getId();
		projectName = dto.getProject().getName();
		projectId = dto.getProject().getId();

		docType = dto.getDocType().getType();

		if (dto.getPaymentTerms() != null) {
			paymentTerms = dto.getPaymentTerms().getType();
		}
		if (dto.getDocumentDate() != null) {
			documentDate = dto.getDocumentDate().toGMTString().substring(0, 10);

		}
		if (dto.getExpiryDate() != null) {
			expiryDate = dto.getExpiryDate().toGMTString().substring(0, 10);
		}
		if (dto.getPaymentDate() != null) {
			paymentDate = dto.getPaymentDate().toGMTString().substring(0, 10);

		}
		object = dto.getObject();
		uniqueId = dto.getUId();
		iva7_percent = dto.getIva7_percent();
		clientReferee = dto.getClientReferee();
		intermediateClient = dto.getIntermediateClient();
		isPaid = dto.getIsPaid();
		projectCode = dto.getProject().getProjectId();
		footerNotes = dto.getFooterNotes();
		internalNotes = dto.getInternalNotes();
	}

	private List<InvoiceLineResponse> mapLines(List<InvoiceLinesDTO> iLines) {
		List<ProjectTimeLineDTO> timeLines = new ArrayList<>();
		iLines.forEach(line -> {
			if (line.getTimeLine() != null) {
				if (!line.getTimeLine().isEmpty()) {
					timeLines.addAll(line.getTimeLine());
				}
			}
		});
		return iLines.stream().map(i -> new InvoiceLineResponse(i)).collect(Collectors.toList());
	}
}