package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.CompanyDTO;

import lombok.Data;

@Data
public class CompanyResponse {

	private Long id;

	private String name;

	private String npa;

	private String municipality;

	private String address;

	private String email;

	private String officePhone;

	private List<ClientTypeResponse> clientType = new ArrayList<>();

	private List<ListOfSectors> sector = new ArrayList<>();

	private String subject;

	private List<NumberOfEmployeesResponse> numberOfEmployees = new ArrayList<>();

	private String code;

	private List<ProjectManageresResponse> aruReferee = new ArrayList<>();

	private List<ListOfCoutrieResponse> nation = new ArrayList<>();

	private String notes;

	private Boolean isActive;

	private Boolean noTouch;

	private String web;

	private List<BelongingListResponse> belongingListid;

	private List<PersonsProjectsResponse> projects;

	private List<PersonRefereeInformationResonse> refereeDetails;

	public CompanyResponse(CompanyDTO company, List<PersonRefereeInformationResonse> refereeDetails) {
		id = company.getId();
		name = company.getName();
		npa = company.getNpa();
		municipality = company.getMunicipality();
		address = company.getAddress();
		email = company.getEmail();
		officePhone = company.getOfficePhone();
		clientType.addAll(company.getClientType().stream().map(cType -> new ClientTypeResponse(cType))
				.collect(Collectors.toList()));
		if (company.getSector() != null) {
			sector.add(new ListOfSectors(company.getSector()));
		}
		if (company.getNumberOfEmployees() != null) {
			numberOfEmployees.add(new NumberOfEmployeesResponse(company.getNumberOfEmployees()));

		}
		code = company.getCode();
		if (company.getAruReferee() != null) {
			aruReferee.add(new ProjectManageresResponse(company.getAruReferee()));
		}
		if (company.getCountry() != null) {
			nation.add(new ListOfCoutrieResponse(company.getCountry()));

		}
		if (company.getBelongingList() != null) {
			belongingListid = company.getBelongingList().stream().map(b -> new BelongingListResponse(b))
					.collect(Collectors.toList());
		}
		if (!company.getProjects().isEmpty()) {
			projects = company.getProjects().stream().map(p -> new PersonsProjectsResponse(p))
					.collect(Collectors.toList());
		}

		notes = company.getNotes();
		noTouch = company.getNoTouch();
		isActive = company.getIsActive();
		web = company.getWeb();
		this.refereeDetails = refereeDetails;

	}
}
