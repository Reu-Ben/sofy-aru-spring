package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectCardsResponse {

	private Long id;

	private String projectId;

	private String ownerName;

	private String projectName;

	private String description;

	private Integer numberOfCandidates;

	private Integer thirdParties;

	private String projectManager;

	private String paymentType;

	private Boolean isActive;

	private String state;

	private String startDate;

	private String projectType;

	private String ammount;

	private String invoiceDueDate;

	private String businessLine;

	private List<ProjectInvoiceAndLinesResponse> invoiceAndLines;

	public ProjectCardsResponse(ProjectDTO project, String ownerName, Integer numberOfCandidates,
			List<ProjectInvoiceAndLinesResponse> invoiceAndLines) {
		id = project.getId();
		projectId = project.getProjectId();
		if (project.getStartDate() != null) {
			startDate = project.getStartDate().toString().substring(0, 11);
		}
		projectType = project.getBusinessline().getType();
		this.ownerName = ownerName;
		projectName = project.getName();
		isActive = project.getIsActive();
		ammount = project.getRate().toString();
		if (project.getPredictedInvoiceDate() != null) {
			invoiceDueDate = project.getPredictedInvoiceDate().toString().substring(0, 11);

		}
		paymentType = project.getChargeType().toString().replace("_", " ");
		state = project.getState().toString();
		projectManager = project.getProjectManager().getName() + " " + project.getProjectManager().getSurname();
		this.numberOfCandidates = numberOfCandidates;
		businessLine = project.getBusinessline().getType();
		this.invoiceAndLines = invoiceAndLines;
	}
}
