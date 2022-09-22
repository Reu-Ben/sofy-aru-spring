package com.softmelon.sofy.model;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
public class UserInformation extends AuditModel {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String contact;

	private Date dateOfBirth;

	private String postCode;

	private String city;

	private String address;

	private SexEnum gender;

	private Boolean notifyBirthday;

	private String hourCost;

	@OneToOne
	private User user;

	@ManyToMany(fetch = FetchType.EAGER)
	private Set<Language> languages = new HashSet<>();
}
