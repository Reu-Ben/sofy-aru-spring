package com.softmelon.sofy.response;

import java.util.Arrays;
import java.util.List;

import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;

import lombok.Data;

@Data
public class PersonRefereeInformationResonse {

	private Long id;

	private List<CompanyListResponse> companyId;

	private String employmentDate;

	private String employmentEndDate;

	private String role;

	private String refereeFullName;

	private String phone;

	private String email;

	private Boolean isWorking;

	private Long refId;

	public PersonRefereeInformationResonse(PersonRefereeDetailsDTO dto) {
		id = dto.getId();
		companyId = Arrays.asList(new CompanyListResponse(dto.getCompany()));
		phone = dto.getPerson().getTelephoneNumber();
		email = dto.getPerson().getMail();
		employmentDate = dto.getDateStart().toString().substring(0, 10);
		isWorking = true;
		if (dto.getDateEnd() != null) {
			isWorking = false;
			employmentEndDate = dto.getDateEnd().toString().substring(0, 10);
		}
		role = dto.getRole();
		refereeFullName = dto.getPerson().getSurname() + " " + dto.getPerson().getName();
		refId = dto.getPerson().getId();

	}

}
