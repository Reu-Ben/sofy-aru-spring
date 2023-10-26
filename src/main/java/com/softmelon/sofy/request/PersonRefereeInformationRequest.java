package com.softmelon.sofy.request;

import java.util.Date;

import lombok.Data;

@Data
public class PersonRefereeInformationRequest {

	private Long companyId;

	private Date employmentDate;

	private Date employmentEndDate;

	private String role;

	private String companyName;
}
