package com.softmelon.sofy.request;

import java.util.List;

import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;

import lombok.Data;

@Data
public class CreateCompanyRequest {

	private String name;

	private String npa;

	private String municipality;

	private String address;

	private String email;

	private String officePhone;

	private List<Long> clientTypeIds;

	private Long sectorId;

	private String subject;

	private NumOfEmployeesEnum numberOfEmployees;

	private String code;

	private Long aruRefereeId;

	private Long nation;

	private String notes;

	private Boolean noTouch;

	private Boolean isActive;

	private String web;
}