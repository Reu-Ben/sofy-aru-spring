package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

import lombok.Data;

@Data
public class ProjectCostDetailsResponse {

	private String projectName;

	private String projectType;

	private String paymentType;

	private String hoursBudget;

	public ProjectCostDetailsResponse(ProjectDTO pDTO) {

		this.projectName = pDTO.getName();
		this.projectType = pDTO.getBusinessline().getType();
		this.paymentType = pDTO.getChargeType().name().toString();
		this.hoursBudget = pDTO.getHoursBudget();
		if (pDTO.getChargeType() == ProjectChargeTypeEnum.TARIFFA_ORARIA_COLLABORARORE) {
			System.out.println("TARIFFA ORRARIA DI COLLABORATORE");
		}

	}

}
