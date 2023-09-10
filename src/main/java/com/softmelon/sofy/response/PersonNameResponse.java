package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class PersonNameResponse {

	private Long id;

	private String fullName;

	private String giftAddress;

	private String surname;

	private String phone;

	private String dob;

	public PersonNameResponse(PersonDTO person) {
		if (person != null) {
			id = person.getId();
			surname = person.getSurname();
			fullName = person.getSurname() + " " + person.getName();
			giftAddress = person.getGiftAddress();
			if (person.getDateOfBirth() != null) {
				dob = person.getDateOfBirth().toString().substring(0, 10);
			}
			phone = person.getPrivatePhoneNumber();

		}

	}

}
