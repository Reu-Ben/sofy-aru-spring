package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;

import lombok.Data;

@Data
public class PersonRefereeDetailsResponse {

	private String companyName;

	private String startDate;

	private String endDate;

	private String role;

	public PersonRefereeDetailsResponse(PersonRefereeDetailsDTO personRefereeDetailsDTO) {

		companyName = personRefereeDetailsDTO.getCompany().getName();
		if (personRefereeDetailsDTO.getDateStart() != null) {
			startDate = personRefereeDetailsDTO.getDateStart().toString().substring(0, 10);
		}
		if (personRefereeDetailsDTO.getDateEnd() != null) {
			endDate = personRefereeDetailsDTO.getDateEnd().toString().substring(0, 10);
		}
		role = personRefereeDetailsDTO.getRole();

	}

}
