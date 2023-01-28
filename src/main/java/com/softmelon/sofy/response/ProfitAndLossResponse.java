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

	private Float profit;

	private Float cp;

	public ProfitAndLossResponse(ProjectDTO dto, String owner, Float total, Float paid, Float notPaid,
			Float thirdPartyCosts, Float totalCollaboratorsCost) {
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
		profit = total - (totalCollaboratorsCost + thirdPartyCosts);
		this.paid = paid.toString();
		this.notPaid = notPaid.toString();
		this.thirdPartyCosts = thirdPartyCosts.toString();
		collaboratorCost = totalCollaboratorsCost.toString();
		if ((thirdPartyCosts != 0 || totalCollaboratorsCost != 0) && total != 0) {
			cp = (float) Math.round(((thirdPartyCosts + totalCollaboratorsCost) * 100) / total);
		} else {
			cp = 0F;
		}
	}

}
