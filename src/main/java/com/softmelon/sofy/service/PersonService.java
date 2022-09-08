package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Person;
import com.softmelon.sofy.response.PersonNameResponse;

@Service
public class PersonService extends PublicService<Person, PersonDTO> {

	public List<PersonNameResponse> getAllPersonName() {
		return super.findAll().stream().map(person -> new PersonNameResponse(person)).collect(Collectors.toList());
	}

}
