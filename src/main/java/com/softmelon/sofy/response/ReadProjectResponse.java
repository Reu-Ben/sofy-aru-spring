package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ReadProjectResponse {

	private ProjectOwnerResonse companyId;

	private String no;

	private String startDate;

	private String endDate;

	private String hourBudget;

	private ProjectManageresResponse projectManagerId;

	private String notes;

	private String tariff;

	private List<ListOfProjectsResponse> projectReferees;

	private String invoiceReferee;

	private String chargeType;

	private List<CompanyListResponse> thirdPartyCosts;

	private PersonNameResponse personId;

	private BusinessLinesResponse businessLineId;

	public ReadProjectResponse(ProjectDTO project, CompanyDTO companyDTO) {
		companyId = new ProjectOwnerResonse(companyDTO);
		startDate = project.getStartDate().toString();
		endDate = project.getEndDate().toString();
		hourBudget = project.getHoursBudget();
		projectManagerId = new ProjectManageresResponse(project.getProjectManager());
		notes = project.getNotes();
		tariff = project.getRate();
		projectReferees = project.getRefreeProjects().stream().map(pro -> new ListOfProjectsResponse(pro))
				.collect(Collectors.toList());
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType().toString();
		// TO REVIEW
		// thirdPartyCosts = project.getThirdPartyCosts().stream().map( t -> new
		// CompanyListResponse(t)).collect(Collectors.toList());
		personId = null;
		businessLineId = new BusinessLinesResponse(project.getBusinessline());
	}

	public ReadProjectResponse(ProjectDTO project, PersonDTO person) {
		companyId = new ProjectOwnerResonse(person);
		startDate = project.getStartDate().toString();
		endDate = project.getEndDate().toString();
		hourBudget = project.getHoursBudget();
		projectManagerId = new ProjectManageresResponse(project.getProjectManager());
		notes = project.getNotes();
		tariff = project.getRate();
		projectReferees = project.getRefreeProjects().stream().map(pro -> new ListOfProjectsResponse(pro))
				.collect(Collectors.toList());
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType().toString();
		// TO REVIEW
		// thirdPartyCosts = project.getThirdPartyCosts().stream().map( t -> new
		// CompanyListResponse(t)).collect(Collectors.toList());
		personId = new PersonNameResponse(person);
		businessLineId = new BusinessLinesResponse(project.getBusinessline());
	}

}
