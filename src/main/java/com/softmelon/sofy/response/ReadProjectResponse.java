package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.dto.ProjectTimeLineDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.dto.ThirdPartyDTO;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

import lombok.Data;

@Data
public class ReadProjectResponse {

	private String ownerType;

	private String projectId;

	private String no;

	private String startDate;

	private String endDate;

	private Integer hourBudget;

	private Integer minsBudget;

	private String owner;

	private String notes;

	private String name;

	private String description;

	private List<ListOfProjectsResponse> relatedProjects = new ArrayList<>();

	private String invoiceReferee;

	private List<ThirdPartyResponse> thirdParties;

	private PersonNameResponse personId;

	private List<BusinessLinesResponse> businessLineId = new ArrayList<>();

	private List<ProjectManageresResponse> projectManagerId = new ArrayList<>();

	private String predictedInvoiceDate;

	private List<CompanyListResponse> companyId = new ArrayList<>();

	private Float rate;

	private ProjectChargeTypeEnum chargeType;

	private List<CandidateResponseV1> candidates;

	private List<PersonNameResponse> privates = new ArrayList<>();

	private List<ReadProjectTimeLineResponse> timeLines = new ArrayList<>();

	private List<ReadProjectTeamMembersResponseV1> teams;

	private List<InvoiceResponse> invoices;

	private String refereeSex;

	private Long id;

	private boolean status;

	public ReadProjectResponse(ProjectDTO project, CompanyDTO companyDTO, List<ThirdPartyDTO> thirdParties,
			List<ListOfProjectsResponse> relatedProjects, List<CandidatedProjectsDTO> candidates,
			List<ProjectTimeLineDTO> timeLines, List<TeamMemberDTO> teams, List<InvoiceResponse> invoices) {

		if (project.getStartDate() != null) {
			startDate = project.getStartDate().toString().substring(0, 10);
		}

		if (companyDTO != null) {
			this.companyId.add(new CompanyListResponse(companyDTO));
			owner = companyDTO.getName();
		}

		if (project.getEndDate() != null) {
			endDate = project.getEndDate().toString().substring(0, 10);
		}
		name = project.getName();
		status = project.getIsActive();
		hourBudget = project.getHoursBudget();
		minsBudget = project.getMinsBudget();
		projectManagerId.add(new ProjectManageresResponse(project.getProjectManager()));
		notes = project.getNotes();
		this.thirdParties = thirdParties.stream().map(party -> new ThirdPartyResponse(party))
				.collect(Collectors.toList());
		rate = project.getRate();
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType();
		personId = null;
		businessLineId.add(new BusinessLinesResponse(project.getBusinessline()));
		this.candidates = candidates.stream().map(c -> new CandidateResponseV1(c)).collect(Collectors.toList());
		if (project.getPredictedInvoiceDate() != null) {
			predictedInvoiceDate = project.getPredictedInvoiceDate().toString().substring(0, 10);

		}
		ownerType = "COMPANY";
		this.relatedProjects = relatedProjects;
		this.timeLines = timeLines.stream().map(c -> new ReadProjectTimeLineResponse(c)).collect(Collectors.toList());
		this.teams = teams.stream().map(t -> new ReadProjectTeamMembersResponseV1(t)).collect(Collectors.toList());
		this.invoices = invoices;
		if (project.getRefereeSex() != null) {
			this.refereeSex = project.getRefereeSex().toString();

		}
		projectId = project.getProjectId();
		id = project.getId();
	}

	public ReadProjectResponse(ProjectDTO project, PersonDTO person, List<ThirdPartyDTO> thirdParties,
			List<ListOfProjectsResponse> relatedProjects, List<CandidatedProjectsDTO> candidates,
			List<ProjectTimeLineDTO> timeLines, List<TeamMemberDTO> teams, List<InvoiceResponse> invoices) {

//		owner = person.getName() + " " + person.getSurname();
		this.privates.add(new PersonNameResponse(person));
		this.thirdParties = thirdParties.stream().map(party -> new ThirdPartyResponse(party))
				.collect(Collectors.toList());
		name = project.getName();
		status = project.getIsActive();
		if (project.getStartDate() != null) {
			startDate = project.getStartDate().toString().substring(0, 10);

		}
		if (project.getEndDate() != null) {
			endDate = project.getEndDate().toString().substring(0, 10);

		}

		if (person != null) {
			owner = person.getSurname() + " " + person.getName();
		}

		hourBudget = project.getHoursBudget();
		projectManagerId.add(new ProjectManageresResponse(project.getProjectManager()));
		notes = project.getNotes();
		rate = project.getRate();
		invoiceReferee = project.getInvoiceReferee();
		chargeType = project.getChargeType();
		minsBudget = project.getMinsBudget();

		personId = new PersonNameResponse(person);
		businessLineId.add(new BusinessLinesResponse(project.getBusinessline()));
		ownerType = "PRIVATE";
		this.candidates = candidates.stream().map(c -> new CandidateResponseV1(c)).collect(Collectors.toList());
		if (project.getPredictedInvoiceDate() != null) {
			predictedInvoiceDate = project.getPredictedInvoiceDate().toString().substring(0, 10);
		}
		this.relatedProjects = relatedProjects;
		this.timeLines = timeLines.stream().map(c -> new ReadProjectTimeLineResponse(c)).collect(Collectors.toList());
		this.teams = teams.stream().map(t -> new ReadProjectTeamMembersResponseV1(t)).collect(Collectors.toList());
		this.invoices = invoices;
		if (project.getRefereeSex() != null) {
			this.refereeSex = project.getRefereeSex().toString();

		}
		projectId = project.getProjectId();
		id = project.getId();

	}
}