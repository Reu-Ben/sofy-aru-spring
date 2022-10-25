package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Person;
import com.softmelon.sofy.model.PersonRefereeDetails;
import com.softmelon.sofy.repository.PersonRefereeDetailsRepository;
import com.softmelon.sofy.response.PersonRefereeDetailsResponse;

@Service
public class PersonRefereeDetailsService extends PublicService<PersonRefereeDetails, PersonRefereeDetailsDTO> {

	@Autowired
	private Person person;

	@Autowired
	private PersonRefereeDetailsRepository personRefereeDetailsRepository;

	public List<PersonRefereeDetailsResponse> findAllPersonId(Long id) {
		return personRefereeDetailsRepository.findAllByPersonId(id).stream()
				.map(person -> PersonRefereeDetailsResponse(super.mapper.toDTO(person))).collect(Collectors.toList());

	}

}
