package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.ClientTypesDTO;
import com.softmelon.sofy.dto.CompanyDTO;

import lombok.Data;

@Data
public class CompanyListResponse {

	private Long id;

	private String name;

	private String municipality;

	private String address;

	private String email;

	private String npa;

	private String officePhone;

	private Long aruRefId;

	private List<ClientTypeResponse> clientTypes;

	private List<String> clientType;

	private String sector;

	private String code;

	private String subject;

	private String numberOfEmployees;

	private String aruReferee;

	private String country;

	private String notes;

	private Boolean noTouch;

	private Boolean isActive;

	private String clientTypesV1;

	private String web;

	private String belongingList;

	public CompanyListResponse(CompanyDTO company) {

		if (company != null) {
			id = company.getId();
			name = company.getName();
			municipality = company.getMunicipality();
			address = company.getAddress();
			email = company.getEmail();
			npa = company.getNpa();
			officePhone = company.getOfficePhone();
			if (company.getClientType() != null) {
				clientType = company.getClientType().stream().map(type -> type.getType()).collect(Collectors.toList());
				clientTypesV1 = "";
				for (ClientTypesDTO type : company.getClientType()) {
					clientTypesV1 += type.getType() + " ";

				}

			}
			if (company.getSector() != null) {
				sector = company.getSector().getName();
			} else {
				sector = "N/A";
			}
			code = company.getCode();
			if (company.getNumberOfEmployees() != null) {
				numberOfEmployees = company.getNumberOfEmployees().getNumber();
			}
			if (company.getAruReferee() != null) {
				aruReferee = company.getAruReferee().getName() + " " + company.getAruReferee().getSurname();
				
				aruRefId = company.getAruReferee().getId();
				
			}
			if (company.getCountry() != null) {
				country = company.getCountry().getName();
			}

			if (company.getNotes() != null) {
				if (company.getNotes().isBlank()) {
					notes = "N/A";
				} else {
					notes = company.getNotes();
				}

			} else {
				notes = "N/A";
			}

			noTouch = company.getNoTouch();
			isActive = company.getIsActive();
			this.web = company.getWeb();
			clientTypes = company.getClientType().stream().map(t -> new ClientTypeResponse(t))
					.collect(Collectors.toList());
			belongingList = company.getBelongingList().stream().map(bl -> bl.getType() + " ")
					.collect(Collectors.toList()).toString();
		}
	}

}