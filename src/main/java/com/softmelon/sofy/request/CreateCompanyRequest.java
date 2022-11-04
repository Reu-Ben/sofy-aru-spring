package com.softmelon.sofy.request;

import java.util.List;

import lombok.Data;

@Data
public class CreateCompanyRequest {

	private String name;

	private String npa;

	private String municipality;

	private String address;

	private String email;

	private List<Long> belongingListIds;

	private String officePhone;

	private List<Long> clientTypeIds;

	private Long sectorId;

	private Long numberOfEmployeesId;

	private Long aruRefereeId;

	private Long nation;

	private String notes;

	private Boolean noTouch;

	private Boolean isActive;

	private String web;
}