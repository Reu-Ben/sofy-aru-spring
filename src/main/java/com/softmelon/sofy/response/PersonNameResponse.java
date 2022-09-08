package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PersonDTO;

import lombok.Data;

@Data
public class PersonNameResponse {
	
	private Long  id;

	private String name;
	
	public PersonNameResponse(PersonDTO person){
		id = person.getId();
		name = person.getName();
		
	} 

}
