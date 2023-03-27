package com.softmelon.sofy.request;

import java.util.Date;
import java.util.List;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;

@Data
public class CreatePersonRequest {

	private String name;

	private String surname;

	private SexEnum sex;

	private Date dateOfBirth;

	private List<Long> personTypeIds;

	private String residenceAddress;
 // CF
	private String npa;

	private String municipality;

	private Long countryId;

	private String nationality;

	private String eductionalTitle;

	private List<Long> belongingListIds;

	private Boolean noTouch;

	private Boolean tribute;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

	private String mail;

	private String privateMail;

	private String giftAddress;

	private Long professionalSectorId;

	private String notes;

	private Boolean birthDayReminder;

	private String professionalExperiences;

	@Nullable
	private Long aruRefereeId;

	@Nullable
	private List<PersonRefereeInformationRequest> refereeInformation;

	@Nullable
	private CreateEducationRequest education;
}
