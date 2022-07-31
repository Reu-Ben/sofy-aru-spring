package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.model.Document;
import com.softmelon.sofy.model.Sector;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CompanyDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private List<SubjectDTO> subject;

	private String code;

	private String phone;

	private String email;

	private String name;

	private Sector sector;

	private String address;

	private NumOfEmployeesEnum numberOfEmployees;

	private String npa;

	private String community;

	private User aruReferee;

	private String note;

	private Boolean isActive;

	private Boolean noTouch;

	private Date date;

	private String Type;

	private List<RelationshipDTO> relationship;

	private List<ProjectDTO> projects;

	private List<InteractionsDTO> interactions;

	//private Document documents;
}
