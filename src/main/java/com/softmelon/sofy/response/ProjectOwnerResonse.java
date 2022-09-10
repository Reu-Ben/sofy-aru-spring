package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class ProjectOwnerResonse {

	private Long id;

	private String name;

	public ProjectOwnerResonse(CompanyDTO company) {
		id = company.getId();
		name = company.getName();
	}

	public ProjectOwnerResonse(PersonDTO person) {
		name = person.getName();
		id = person.getId();
	}
}
