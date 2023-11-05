package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.PersonTypeDTO;

import lombok.Data;

@Data
public class PersonCardsResponseV1 {

	private Long id;

	private String dateOfBirth;

	private String residenceAddress;

	private String fullName;

	private String country;

	private String eductionalTitle;

	private String npa;

	private String municipality;

	private String telephoneNumber;

	private String privatePhoneNumber;

	private String mobile;

 
	private String mail;

	private String privateMail;

	private String professionalSector;

	private String notes;

	private String personTypeAbr;

	private List<PersonTypeResponse> personType;

	private String surname;

	public PersonCardsResponseV1(PersonDTO dto) {
		id = dto.getId();
		surname = dto.getSurname();

		fullName = dto.getSurname() + "  " + dto.getName();

		// state = dto.getState().toString();
		if (dto.getNation() != null) {
			country = dto.getNation().getName();
		}
		if (dto.getDateOfBirth() != null) {
			dateOfBirth = dto.getDateOfBirth().toString().substring(0, 11);
		}
		residenceAddress = dto.getResidenceAddress();
		npa = dto.getNpa();

		mail = dto.getMail();
		telephoneNumber = dto.getTelephoneNumber();
		privateMail = dto.getPrivateMail();
		privatePhoneNumber = dto.getPrivatePhoneNumber();
		mobile = dto.getTelephoneNumber();
		if (dto.getProfessionalSector() != null) {
			professionalSector = dto.getProfessionalSector().getName();
		} else {
			professionalSector = "N/A";
		}
		municipality = dto.getMunicipality();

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
