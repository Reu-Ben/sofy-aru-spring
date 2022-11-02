package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class SystemClientsResponseV1 {

	private Long id;

	private String fullName;

	private String type;

	public SystemClientsResponseV1(CompanyDTO company) {
		id = company.getId();
		fullName = company.getName();
		type = "COMPANY";
	}

	public SystemClientsResponseV1(PersonDTO person) {
		id = person.getId();
		fullName = person.getName();
		type = "PERSON";
	}

}