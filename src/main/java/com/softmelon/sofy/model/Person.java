package com.softmelon.sofy.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.BelonginListEnum;
import com.softmelon.sofy.staticEnum.SexEnum;
import com.softmelon.sofy.staticEnum.StateEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = false)
public class Person extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String name;

	private String surname;

	private SexEnum sex;

	private Date dateOfBirth;

	private StateEnum state;

	private String residenceAddress;

	private String npa;

	private String municipality;

	@OneToOne
	private Country nation;

	private String nationality;

	private String eductionalTitle;

	private BelonginListEnum belongingList;

	private Boolean noTouch;

	private Boolean tribute;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

	private String mail;

	private String privateMail;

	@OneToOne
	private Sector professionalSector;

	private String notes;

	@OneToOne
	@Nullable
	private Eductaion education;

	@OneToMany
	private List<Project> projects = new ArrayList<>();

	@ManyToMany
	private List<Project> candidatedProjects;

}