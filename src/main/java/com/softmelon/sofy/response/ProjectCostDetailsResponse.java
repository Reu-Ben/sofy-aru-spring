package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

import lombok.Data;

@Data
public class ProjectCostDetailsResponse {

	private String projectName;

	private String projectType;

	private String paymentType;

	private String hoursBudget;

	private List<ProjectTeamMembersResponse> member;

	private List<InvoiceCalculationResponse> alreadyInvoiced;

	private Boolean teamMembers;

	private Float total;

	private String rate;

	public ProjectCostDetailsResponse(ProjectDTO pDTO, List<TeamMemberDTO> team,
			List<InvoiceCalculationResponse> invoiced) {

		this.projectName = pDTO.getName();
		this.projectType = pDTO.getBusinessline().getType();
		this.paymentType = pDTO.getChargeType().name().toString();
		this.hoursBudget = pDTO.getHoursBudget();
		this.rate = pDTO.getRate();
		if (pDTO.getChargeType() == ProjectChargeTypeEnum.TARIFFA_ORARIA_COLLABORARORE && !team.isEmpty()) {
			this.teamMembers = true;
			this.member = team.stream().map(t -> new ProjectTeamMembersResponse(t)).collect(Collectors.toList());
		}
		alreadyInvoiced = invoiced;
	}

}
