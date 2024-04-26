package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class ProfitAndLossResponse {

	private Long id;

	private String projectId;

	private String projectOwner;

	private String projectName;

	private boolean projectStatus;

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

	private Long businessLineId;

	private Long projectManagerId;

	private String projectManager;

	private String hourBudget;

	private String teamMembers;
	
	private Float totalWorkedHours ;

	public ProfitAndLossResponse(ProjectDTO dto, String owner, Float total, Float paid, Float notPaid,
			Float thirdPartyCosts, Float totalCollaboratorsCost, List<TeamMemberDTO> team, Float totalWorkedHours) {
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
		projectStatus = dto.getIsActive();
		businessLineId = dto.getBusinessline().getId();
		Integer hoursBugdet = dto.getHoursBudget(), minsBudget = dto.getMinsBudget();
		hourBudget = ((hoursBugdet != null) ? hoursBugdet.toString() : "0") + ":"
				+ ((minsBudget != null) ? minsBudget.toString() : "0");
		id = dto.getId();
		projectManagerId = dto.getProjectManager().getId();
		projectManager = dto.getProjectManager().getName() + " " + dto.getProjectManager().getSurname();
		this.total = total.toString();
		profit = Float.parseFloat(GenericUtils.swissRound(total - (totalCollaboratorsCost + thirdPartyCosts)));
		this.paid = paid.toString();
		this.notPaid = notPaid.toString();
		this.thirdPartyCosts = GenericUtils.swissRound(thirdPartyCosts); // .toString();
		collaboratorCost = GenericUtils.swissRound(totalCollaboratorsCost); // .toString();

		if ((thirdPartyCosts != 0 || totalCollaboratorsCost != 0) && total != 0) {
			cp = (float) Math.round((profit * 100) / Float.parseFloat(this.total));
		} else {
			cp = 0F;
		}
		teamMembers = teamMemberComposer(team);
		this.totalWorkedHours = totalWorkedHours;
	}

	private String teamMemberComposer(List<TeamMemberDTO> dto) {
		String members = "";
		for (TeamMemberDTO member : dto) {
			members += member.getMember().getInitials().concat(",");
		}
		return members;
	}

}
