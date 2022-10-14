package com.softmelon.sofy.response;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class PersonRespone {

	private Long id;

	private String name;

	private String surname;

	private String sex;

	private Date dateOfBirth;

	private String state;

	private String residenceAddress;

	private String npa;

	private String municipality;

	private List<ListOfCoutrieResponse> country = new ArrayList<>();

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

	private List<ListOfSectors> sector = new ArrayList<>();

	private String notes;

	public PersonRespone(PersonDTO person) {
		id = person.getId();
		name = person.getName();
		surname = person.getSurname();
		sex = person.getSex().toString();
		dateOfBirth = person.getDateOfBirth();
		// state = person.getState().toString();
		country.add(new ListOfCoutrieResponse(person.getNation()));
		residenceAddress = person.getResidenceAddress();
		npa = person.getNpa();
		municipality = person.getMunicipality();
		nationality = person.getNationality();
		eductionalTitle = person.getEductionalTitle();
		belongingList = person.getBelongingList().toString();
		noTouch = person.getNoTouch();
		tribute = person.getTribute();
		telephoneNumber = person.getTelephoneNumber();
		privatePhoneNumber = person.getPrivatePhoneNumber();
		mobile = person.getTelephoneNumber();
		mail = person.getMail();
		privateMail = person.getPrivateMail();
		notes = person.getNotes();
		sector.add(new ListOfSectors(person.getProfessionalSector()));

	}
}
