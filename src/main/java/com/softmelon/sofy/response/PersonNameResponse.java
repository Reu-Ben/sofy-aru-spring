package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class PersonNameResponse {
	
	private Long  id;

	private String name;
	
	private String surname;
	
	public PersonNameResponse(PersonDTO person){
		id = person.getId();
		name = person.getName();
		surname = person.getSurname();
		
	} 

}
