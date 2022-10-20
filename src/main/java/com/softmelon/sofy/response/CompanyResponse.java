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

	public CompanyResponse(CompanyDTO company) {
		id = company.getId();
		name = company.getName();
		npa = company.getNpa();
		municipality = company.getMunicipality();
		address = company.getAddress();
		email = company.getEmail();
		officePhone = company.getOfficePhone();
		clientType.addAll(company.getClientType().stream().map(cType -> new ClientTypeResponse(cType))
				.collect(Collectors.toList()));
		sector.add(new ListOfSectors(company.getSector()));
		subject = company.getSubject();
		numberOfEmployees.add(new NumberOfEmployeesResponse(company.getNumberOfEmployees()));
		code = company.getCode();
		aruReferee.add(new ProjectManageresResponse(company.getAruReferee()));
		nation.add(new ListOfCoutrieResponse(company.getCountry()));
		notes = company.getNotes();
		noTouch = company.getNoTouch();
		isActive = company.getIsActive();
		web = company.getWeb();

	}
}
