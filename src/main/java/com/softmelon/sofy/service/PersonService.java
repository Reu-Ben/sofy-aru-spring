package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Person;
import com.softmelon.sofy.repository.PersonRepository;
import com.softmelon.sofy.response.PersonNameResponse;

@Service
public class PersonService extends PublicService<Person, PersonDTO> {

	@Autowired
	private PersonRepository personRepository;

	public List<PersonNameResponse> getAllPersonName() {
		return super.findAll().stream().map(person -> new PersonNameResponse(person)).collect(Collectors.toList());
	}

	public PersonDTO findByProjectId(Long id) {
		return super.mapper.toDTO(personRepository.findByProjectsId(id));
	}

	public Integer findNumberOfPeopleOnAProject(Long id) {
		return personRepository.findAllBycandidatedProjectsId(id).size();	
	}
	
	public List<PersonDTO> findAllPeopleOnAProject(Long projectId) {
		return super.mapper.toDTO(personRepository.findAllBycandidatedProjectsId(projectId));
	}

}
