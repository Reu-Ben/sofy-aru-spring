package com.softmelon.sofy.model;

import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = false)
public class Company extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
	private List<Subject> subject;

	private String code;

	private String phone;

	private String email;

	private String name;

	@OneToOne
	private Sector sector;

	private String address;

	private NumOfEmployeesEnum numberOfEmployees;

	private String npa;

	private String community;

	@OneToOne
	private User aruReferee;

	private String note;

	@Column(columnDefinition="boolean default false")
	private Boolean isActive;

	@Column(columnDefinition="boolean default false")
	private Boolean noTouch;

	private Date date;

	private String Type;

	@OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
	private List<Relationship> relationship;

	@OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
	private List<Project> projects;

	@OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
	private List<Interactions> interactions;

	//private Document documents;
}
