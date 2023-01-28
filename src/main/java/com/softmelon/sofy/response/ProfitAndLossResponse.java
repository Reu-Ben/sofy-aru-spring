package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProfitAndLossResponse {

	private Long id;

	private String projectId;

	private String projectOwner;

	private String projectName;

	private String projetType;

	private String description;

	private String paymentType;

	private String commenceDate;

	private String total;

	private String paid;

	private String notPaid;

	private String thirdPartyCosts;

	private String collaboratorCost;

	public ProfitAndLossResponse(ProjectDTO dto, String owner, Float total, Float paid, Float notPaid,
			String thirdPartyCosts, Float totalCollaboratorsCost) {
		this.projectId = dto.getProjectId();
		this.projectOwner = owner;
		projetType = dto.getBusinessline().getType();
		description = dto.getNotes();
		if (dto.getChargeType() != null) {
			paymentType = dto.getChargeType().toString().replace("_", " ");
		}
		if (dto.getStartDate() != null) {
			commenceDate = dto.getStartDate().toString().substring(0, 10);
		}
		projectName = dto.getName();
		id = dto.getId();
		this.total = total.toString();
		this.paid = paid.toString();
		this.notPaid = notPaid.toString();
		this.thirdPartyCosts = thirdPartyCosts;
		collaboratorCost = totalCollaboratorsCost.toString();

	}

}
