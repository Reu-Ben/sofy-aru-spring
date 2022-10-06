package com.softmelon.sofy.dto;

import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;
import com.softmelon.sofy.staticEnum.clientTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CompanyDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private List<ProjectDTO> projects;

	private String municipality;

	private String address;

	private String email;

	private String npa;

	private String officePhone;

	private clientTypeEnum ClientType;

	private SectorDTO sector;

	private String code;

	private String subject;

	private NumOfEmployeesEnum numberOfEmployees;

	private UserDTO aruReferee;

	private CountryDTO country;

	private String notes;

	private Boolean noTouch;

	private String web;

}