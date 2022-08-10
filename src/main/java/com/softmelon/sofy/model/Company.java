package com.softmelon.sofy.model;

import java.util.List;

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

	private String uniqueCode;

	private String name;

	private String address;

	private String webUrl;

	private Boolean active;

	private Boolean noTouch;

	private String phone;

	private String notes;

	private String email;

	@OneToOne
	private Sector sector;

	private NumOfEmployeesEnum numberOfEmployees;

	@OneToOne
	private User aruReferee;

	@OneToMany(mappedBy = "company")
	private List<Project> projects;

	@OneToMany(mappedBy = "company")
	private List<Document> documents;

	@OneToMany(mappedBy = "company")
	private List<Person> companyReferee;

	@OneToMany
	private List<Offer> offers;

	// TO REVIEW
	private String socialCircle;

	// TO REVIEW
	private String marketingCampaign;
}
