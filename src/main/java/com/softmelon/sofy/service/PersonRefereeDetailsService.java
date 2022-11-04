package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonRefereeDetailsDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.PersonRefereeDetails;
import com.softmelon.sofy.repository.PersonRefereeDetailsRepository;
import com.softmelon.sofy.response.PersonRefereeDetailsResponse;

@Service
public class PersonRefereeDetailsService extends PublicService<PersonRefereeDetails, PersonRefereeDetailsDTO> {

	public List<PersonRefereeDetailsResponse> findAllPersonId(Long id) {
		return ((PersonRefereeDetailsRepository) repository).findAllByPersonId(id).stream()
				.map(details -> new PersonRefereeDetailsResponse(super.mapper.toDTO(details)))
				.collect(Collectors.toList());
	}

	public List<PersonRefereeDetailsDTO> findDetailsAllPersonId(Long id) {
		return super.mapper.toDTO(((PersonRefereeDetailsRepository) repository).findAllByPersonId(id));
	}

	public List<PersonRefereeDetailsDTO> findAllByCompanyId(Long companyId) {
		return super.mapper.toDTO(((PersonRefereeDetailsRepository) repository).findAllByCompanyId(companyId));
	}
}
