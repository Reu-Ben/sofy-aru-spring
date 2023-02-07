package com.softmelon.sofy.response;

import java.util.Date;
import java.util.List;

import org.springframework.lang.Nullable;

import com.softmelon.sofy.request.CreateEducationRequest;
import com.softmelon.sofy.request.UpdatePersonRefereeInformationRequest;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;

@Data
public class UpdatePersonRequest {

	private String name;

	private String surname;

	private SexEnum sex;

	private Date dateOfBirth;

	private List<Long> personTypeIds;

	private String residenceAddress;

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

	private String professionalExperiences;

	private Long professionalSectorId;

	private String notes;

	private Boolean birthDayReminder;

	private Long companyId;

	@Nullable
	private List<UpdatePersonRefereeInformationRequest> refereeInformation;

	@Nullable
	private CreateEducationRequest education;

	private Long aruRefereeId;
}
