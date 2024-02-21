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

	private Long professionalSectorId;

	private String notes;

	private String personTypeAbr;

	private List<PersonTypeResponse> personType;

	private String surname;

	private boolean tribute;

	private String belongingList;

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

		tribute = dto.getTribute();

		privateMail = dto.getPrivateMail();

		telephoneNumber = dto.getTelephoneNumber();
		privatePhoneNumber = dto.getPrivatePhoneNumber();
		mobile = dto.getMobile();

		if (dto.getProfessionalSector() != null) {
			professionalSector = dto.getProfessionalSector().getName();
			professionalSectorId = dto.getProfessionalSector().getId();
		} else {
			professionalSector = "N/A";
			professionalSectorId = null;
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
		belongingList = dto.getBelongingList().stream().map(l -> l.getType()).collect(Collectors.toList()).toString();
	}
}
