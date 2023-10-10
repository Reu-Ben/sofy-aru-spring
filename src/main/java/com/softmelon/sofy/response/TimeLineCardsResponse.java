package com.softmelon.sofy.response;

import java.text.DecimalFormat;

import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class TimeLineCardsResponse {

	private Long id;

	private ListOfProjectsResponse project;

	private String activityType;

	private String candidate;

	private Long candidateId;

	private Long collaboratorId;

	private String collaborator;

	private String collaboratorCost;

	private String date;

	private String swissDate;

	private Boolean invoiced;

	private String time;

	private String details;

	private String projectOwner;

	private String projectCode;

	private String timeV2;

	public TimeLineCardsResponse(ProjectTimeLineDTO dto, TeamMemberDTO teamMember) {
		id = dto.getId();
		projectOwner = dto.getProject().getOwnerName();
		projectCode = dto.getProject().getProjectId();
		project = new ListOfProjectsResponse(dto.getProject());
		if (teamMember != null) {
			collaboratorCost = GenericUtils.swissRound(Float.parseFloat(teamMember.getCost()));
		}
		if (dto.getCandidate() != null) {
			candidateId = dto.getCandidate().getId();
			candidate = dto.getCandidate().getName() + " " + dto.getCandidate().getSurname();

		}

		collaborator = dto.getCollaborator().getName() + " " + dto.getCollaborator().getSurname();
		collaboratorId = dto.getCollaborator().getId();
		if (dto.getDate() != null) {
			date = dto.getDate().toString().substring(0, 10);
			swissDate = GenericUtils.swissDate(dto.getDate());

		}
		if (dto.getDetails() != null) {
			if (!dto.getDetails().isBlank()) {
				details = dto.getDetails();
			} else {
				details = "N/A";
			}
		} else {
			details = "N/A";
		}
		time = dto.getHours() + "H" + dto.getMins() + "MINS";

		DecimalFormat df = new DecimalFormat("0.00");
		timeV2 = df.format(dto.getHours() + (dto.getOrigionalMins() / 60));

		if (dto.getActivityType() != null) {
			activityType = dto.getActivityType().getBusinessLine();

		} else {
			activityType = "N/A";
		}
		invoiced = dto.getInvoiced();
	}
}
