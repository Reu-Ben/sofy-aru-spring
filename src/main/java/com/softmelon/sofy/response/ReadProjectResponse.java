package com.softmelon.sofy.response;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.request.CreateThirdPartyRequest;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;
import com.softmelon.sofy.staticEnum.ProjectOwnerTypeEnum;

import lombok.Data;

@Data
public class ReadProjectResponse {

	private ProjectOwnerResonse companyId;
	
	private String ownerType;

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
	
	/*
	 * 	@Nullable
	private Long companyId;

	@Nullable
	private Long personId;

	private Long businessLineId;

	private String description;

	private Date startDate;

	private Date endDate;

	private String hourBudget;

	private Long projectManagerId;

	private String notes;

	private Date predictedInvoiceDate;

	private String tariff;

	private List<Long> projectReferees;

	private String invoiceReferee;

	private ProjectChargeTypeEnum chargeType;

	@Nullable
	private List<CreateThirdPartyRequest> thirdParties;

	private String name;
	 * 
	 * 
	 */

	public ReadProjectResponse(ProjectDTO project, CompanyDTO companyDTO) {
		companyId = new ProjectOwnerResonse(companyDTO);
		startDate = project.getStartDate().toString();
		endDate = project.getEndDate().toString();
		hourBudget = project.getHoursBudget();
		projectManagerId = new ProjectManageresResponse(project.getProjectManager());
		notes = project.getNotes();
		tariff = project.getRate();
	//	projectReferees = project.getRefreeProjects().stream().map(pro -> new ListOfProjectsResponse(pro))
		//		.collect(Collectors.toList());
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType().toString();
		personId = null;
		businessLineId = new BusinessLinesResponse(project.getBusinessline());
		ownerType = "COMPANY";
	}

	public ReadProjectResponse(ProjectDTO project, PersonDTO person) {
		companyId = new ProjectOwnerResonse(person);
		startDate = project.getStartDate().toString();
		endDate = project.getEndDate().toString();
		hourBudget = project.getHoursBudget();
		projectManagerId = new ProjectManageresResponse(project.getProjectManager());
		notes = project.getNotes();
		tariff = project.getRate();
	//	projectReferees = project.getRefreeProjects().stream().map(pro -> new ListOfProjectsResponse(pro))
		//		.collect(Collectors.toList());
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType().toString();
		personId = new PersonNameResponse(person);
		businessLineId = new BusinessLinesResponse(project.getBusinessline());
		ownerType="PRIVATE";
	}

}
