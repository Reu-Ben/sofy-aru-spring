package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.PersonTypeDTO;

import lombok.Data;

@Data
public class PersonCardsResponse {

	private Long id;

	private String fullName;

	private String dateOfBirth;

	private String state;

	private String residenceAddress;

	private String npa;

	private String municipality;

	private String country;

	private String nationality;

	private String eductionalTitle;

	private String belongingList;

	private Boolean noTouch;

	private Boolean tribute;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

	private String mail;

	private String privateMail;

	private String professionalSector;

	private String notes;

	private String sex;

	private String personTypeAbr;

	private List<PersonTypeResponse> personType;

	private String skills;

	private String education;

	private String surname;

	private String workExperience;

	public PersonCardsResponse(PersonDTO dto) {
		id = dto.getId();
		surname = dto.getSurname();
		skills = dto.getEducation().getTechSkills();
		education = dto.getEducation().getEducation();
		workExperience = dto.getProfessionalExperiences();
		if (dto.getSex() != null) {
			sex = dto.getSex().toString();
		}
		fullName = dto.getSurname() + "  " + dto.getName();
		if (dto.getDateOfBirth() != null) {
			dateOfBirth = dto.getDateOfBirth().toString().substring(0, 11);
		}
		// state = dto.getState().toString();
		residenceAddress = dto.getResidenceAddress();
		npa = dto.getNpa();
		municipality = dto.getMunicipality();
		if (dto.getNation() != null) {
			country = dto.getNation().getName();
		}
		mail = dto.getMail();
		nationality = dto.getNationality();
		belongingList = dto.getBelongingList().stream().map(l -> l.getType()).collect(Collectors.toList()).toString();
		noTouch = dto.getNoTouch();
		tribute = dto.getTribute();
		telephoneNumber = dto.getTelephoneNumber();
		privateMail = dto.getPrivateMail();
		privatePhoneNumber = dto.getPrivatePhoneNumber();
		mobile = dto.getTelephoneNumber();
		if (dto.getProfessionalSector() != null) {
			professionalSector = dto.getProfessionalSector().getName();
		} else {
			professionalSector = "N/A";
		}
		notes = dto.getNotes();
		String pTypeComposer = "";

		for (PersonTypeDTO p : dto.getType()) {
			if (p.getType().equals("POTENZIALE CANDIDATO")) {
				pTypeComposer += "PC ";
			}
			if (p.getType().equals("REFERENTE")) {
				pTypeComposer += "REF ";
			}
			if (p.getType().equals("CLIENTE")) {
				pTypeComposer += "CL ";
			}
		}
		personType = dto.getType().stream().map(pType -> new PersonTypeResponse(pType)).collect(Collectors.toList());
		this.personTypeAbr = pTypeComposer;

	}
}
