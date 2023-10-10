package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.service.utils.GenericUtils;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

import lombok.Data;

@Data
public class ProjectCostDetailsResponse {

	private String projectName;

	private String projectType;

	private String paymentType;

	private Integer hoursBudget;

	private List<ProjectTeamMembersResponse> member;

	private List<InvoiceCalculationResponse> alreadyInvoiced;

	private Boolean teamMembers;

	private Float total;

	private Float rate;

	private String due;

	public ProjectCostDetailsResponse(ProjectDTO pDTO, List<TeamMemberDTO> team,
			List<InvoiceCalculationResponse> invoiced) {

		this.projectName = pDTO.getName();
		this.projectType = pDTO.getBusinessline().getType();
		this.paymentType = pDTO.getChargeType().name().toString();
		this.hoursBudget = pDTO.getHoursBudget();
		this.rate = Float.parseFloat(GenericUtils.swissRound(pDTO.getRate()));
		if (!team.isEmpty()) {
			this.teamMembers = true;
			this.member = team.stream().map(t -> new ProjectTeamMembersResponse(t)).collect(Collectors.toList());
		}
		alreadyInvoiced = invoiced;
		due = this.getDue(pDTO);
	}

	private String getDue(ProjectDTO p) {

		if (p.getChargeType() == ProjectChargeTypeEnum.FORFAIT_PROGETTO) {
			return String.valueOf(GenericUtils.swissRound(p.getRate() - this.getTotalOfInvoice(alreadyInvoiced)));
		}

		if (p.getChargeType() == ProjectChargeTypeEnum.TARIFFA_ORARIA_COLLABORATORE) {
			return "N/A"; // p.getRate() - this.getTotalOfInvoice(alreadyInvoiced);
		}
		if (p.getChargeType() == ProjectChargeTypeEnum.TARIFFA_ORARIA_DI_PROGETTO) {
			return "N/A"; // p.getRate() - this.getTotalOfInvoice(alreadyInvoiced);
		}
		return null;
	}

	private Float getTotalOfInvoice(List<InvoiceCalculationResponse> invoiced) {
		Float sum = 0F;
		for (InvoiceCalculationResponse invoice : invoiced) {
			sum += invoice.getSum();
		}
		return sum;
	}

}
