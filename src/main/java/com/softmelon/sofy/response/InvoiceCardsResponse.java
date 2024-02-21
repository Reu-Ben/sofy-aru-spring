package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class InvoiceCardsResponse {

	private Long id;

	private String projectName;

	private String docType;

	private Long docTypeId;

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

	private String projectOwner;

	private Float totalInvoiced;

	private String totalInvoicedV1;

	private String totalInvoicedWithIva;

	private String invoiceOwner;

	private String projectNotes;

	private Long businessLineId;

	private Long projectManagerId;

	private String projectManager;

	private List<ProjectTeamMembersResponse> team;

	public InvoiceCardsResponse(InvoiceDTO dto) {
		id = dto.getId();
		projectName = dto.getProject().getName();
		projectId = dto.getProject().getId();
		projectOwner = dto.getProject().getOwnerName();
		projectManagerId = dto.getProject().getProjectManager().getId();
		projectManager = dto.getProject().getProjectManager().getName() + " "
				+ dto.getProject().getProjectManager().getSurname();
		docType = dto.getDocType().getType();
		docTypeId = dto.getDocType().getId();
		businessLineId = dto.getProject().getBusinessline().getId();
		if (dto.getPaymentTerms() != null) {
			paymentTerms = dto.getPaymentTerms().getType();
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
		if (dto.getTotalInvoiced() != null) {
			if (dto.getIva7_percent()) {
				Float withIva = (float) ((dto.getTotalInvoiced() * 8.1) / 100);

				totalInvoicedWithIva = GenericUtils.swissRound(withIva + dto.getTotalInvoiced());
			} else {
				totalInvoicedWithIva = GenericUtils.swissRound(dto.getTotalInvoiced());

			}
			totalInvoicedV1 = GenericUtils.swissRound(dto.getTotalInvoiced());
			totalInvoiced = dto.getTotalInvoiced();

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
		projectNotes = dto.getProject().getNotes();
	}

	public void setTeam(TeamMemberDTO teamMember) {

		if (Objects.isNull(team)) {
			team = new ArrayList<>();
		}
		team.add(new ProjectTeamMembersResponse(teamMember));
	}

}