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

	public ProfitAndLossResponse(ProjectDTO dto, String owner) {
		this.projectId = dto.getProjectId();
		this.projectOwner = owner;
		projetType = dto.getBusinessline().getType();
		description = dto.getNotes();
		paymentType = dto.getChargeType().toString().replace("_", " ");
		commenceDate = dto.getStartDate().toString().substring(0, 10);
		projectName = dto.getName();
		id = dto.getId();
	}

}
