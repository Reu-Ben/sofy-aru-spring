package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class UpdatePersonRefereeInformationRequest {

	private Long id;

	private Long companyId;

	private Date employmentDate;

	private Date employmentEndDate;

	private String role;

}

 