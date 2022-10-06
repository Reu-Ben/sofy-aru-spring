package com.softmelon.sofy.request;

import com.softmelon.sofy.staticEnum.clientType;

import lombok.Data;

@Data
public class CreateCompanyRequest {

	private String name;

	private String npa;

	private String municipality;

	private String sector;

	private String address;

	private String phone;

	private String email;

	private String officePhone;

	private Long countryId;

	private clientType clientType;

	private Long sectorId;

	private String subject;

	private String numberOfEmployees;

	private String code;

	private Long aruRefereeId;

	private Long nationId;

	private String notes;

	private Boolean noTouch;
}
