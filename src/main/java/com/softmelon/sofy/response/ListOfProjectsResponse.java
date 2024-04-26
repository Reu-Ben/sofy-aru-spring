package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ListOfProjectsResponse {

	private Long id;

	private String projectId;

	private String name;

	private Boolean isActive;

	private String cost;

	private String invoiceDate;

	private String ownerName;

	private String notes;

	private Long teamMemberId;

	private Long businessLineId;

	private String bussinessLineType;
	
	private String chargeType;

	public ListOfProjectsResponse(ProjectDTO project) {
		id = project.getId();
		name = project.getName();
		if (project.getPredictedInvoiceDate() != null) {
			invoiceDate = project.getPredictedInvoiceDate().toString().substring(0, 10);
		}
		projectId = project.getProjectId();
		project.getProjectId();
		isActive = project.getIsActive();
		ownerName = project.getOwnerName();
		cost = String.valueOf(project.getRate());
		notes = project.getNotes();
		teamMemberId = project.getProjectManager().getId();
		businessLineId = project.getBusinessline().getId();
		bussinessLineType = project.getBusinessline().getType();
		chargeType = project.getChargeType().name();
	}
}
