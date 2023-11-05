package com.softmelon.sofy.model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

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

	private String name;

	@OneToMany
	private List<Project> projects;

	private String municipality;

	private String email;

	private String npa;

	private String address;

	private String officePhone;

	@ManyToMany
	private List<ClientTypes> ClientType;

	@OneToOne
	private Sector sector;

	private String code;

	@OneToOne
	private User aruReferee;

	@ManyToMany
	private List<PersonBelonginList> belongingList;

	@OneToOne
	private NumberOfEmployees numberOfEmployees;

	@OneToOne
	private Country country;

	@Lob
	@Column(columnDefinition = "LONGTEXT", length = 50000)
	private String notes;

	private Boolean noTouch;

	private Boolean isActive;

	private String web;

}