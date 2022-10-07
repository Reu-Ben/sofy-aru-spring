package com.softmelon.sofy.request;

import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;
import com.softmelon.sofy.staticEnum.clientTypeEnum;

import lombok.Data;

@Data
public class CreateCompanyRequest {

	private String name;

	private String npa;

	private String municipality;

	private String address;

	private String email;

	private String officePhone;

	private clientTypeEnum clientType;

	private Long sectorId;

	private String subject;

	private NumOfEmployeesEnum numberOfEmployees;

	private String code;

	private Long aruRefereeId;

	private Long nation;

	private String notes;

	private Boolean noTouch;

	private String web;
}