package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.CandidatedProjectsDTO;
import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class PersonRespone {

	private Long id;

	private String name;

	private String surname;

	private String sex;

	private String dateOfBirth;

	private List<PersonTypeResponse> personTypeIds;

	private String residenceAddress;

	private String npa;

	private String municipality;

	private List<ListOfCoutrieResponse> countryId = new ArrayList<>();

	private String nationality;

	private String eductionalTitle;

	private List<BelongingListResponse> belongingListIds;

	private Boolean noTouch;

	private Boolean tribute;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

	private String mail;

	private String privateMail;

	private String giftAddress;

	private List<ListOfSectors> professionalSectorId = new ArrayList<>();

	private String professionalExperiences;

	private String notes;

	private Boolean birthDayReminder;

	private EducationResponse education;

	private Boolean birthDayReminer;

	private List<PersonRefereeInformationResonse> refereeDetails;

	private List<PersonsProjectsResponse> projects;

	private List<PersonsProjectsResponse> candidatedProjects;

	private Boolean showBirthdayAddress;

	private String shippingAddress;

	private List<ProjectManageresResponse> aruRefereeId;

	public PersonRespone(PersonDTO person, List<PersonRefereeInformationResonse> refereeDetails,
			List<CandidatedProjectsDTO> candidatedProjects) {
		String dateS = person.getDateOfBirth().toString().substring(0, 10).replaceAll("-", ",");

		System.out.println(" swiss version of  Person date of birth : " + dateS);

		shippingAddress = person.getGiftAddress();
		id = person.getId();
		name = person.getName();
		surname = person.getSurname();
		personTypeIds = person.getType().stream().map(type -> new PersonTypeResponse(type))
				.collect(Collectors.toList());
		if (person.getDateOfBirth() != null) {
			dateOfBirth = person.getDateOfBirth().toString().substring(0, 11);
		}
		countryId.add(new ListOfCoutrieResponse(person.getNation()));
		sex = person.getSex().toString();
		nationality = person.getNationality();
		residenceAddress = person.getResidenceAddress();
		npa = person.getNpa();
		municipality = person.getMunicipality();
		noTouch = person.getNoTouch();
		tribute = person.getTribute();
		telephoneNumber = person.getTelephoneNumber();
		privatePhoneNumber = person.getPrivatePhoneNumber();
		mobile = person.getTelephoneNumber();
		mail = person.getMail();
		privateMail = person.getPrivateMail();
		notes = person.getNotes();
		if (person.getAruReferee() != null) {
			aruRefereeId = Arrays.asList(new ProjectManageresResponse(person.getAruReferee()));
		}
		if (person.getProfessionalSector() != null) {
			professionalSectorId.add(new ListOfSectors(person.getProfessionalSector()));
		}
		birthDayReminder = person.getBirthDayReminder();
		professionalExperiences = person.getProfessionalExperiences();
		birthDayReminer = person.getBirthDayReminder();
		giftAddress = person.getGiftAddress();
		belongingListIds = person.getBelongingList().stream().map(l -> new BelongingListResponse(l))
				.collect(Collectors.toList());
		education = new EducationResponse(person.getEducation());
		this.refereeDetails = refereeDetails;
		if (!person.getProjects().isEmpty()) {
			this.projects = person.getProjects().stream().map(p -> new PersonsProjectsResponse(p))
					.collect(Collectors.toList());
		}
		if (!candidatedProjects.isEmpty()) {
			this.candidatedProjects = candidatedProjects.stream().map(p -> new PersonsProjectsResponse(p.getProject(),
					p.getState().getState(), p.getId(), p.getDate().toString())).collect(Collectors.toList());
		}
		if (person.getTribute() && person.getBirthDayReminder()) {
			this.showBirthdayAddress = true;
		} else {
			this.showBirthdayAddress = false;
		}
	}
}
