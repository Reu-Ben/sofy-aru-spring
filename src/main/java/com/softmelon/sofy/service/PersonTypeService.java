package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PersonTypeDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.PersonType;
import com.softmelon.sofy.response.PersonTypeResponse;

@Service
public class PersonTypeService extends PublicService<PersonType, PersonTypeDTO> {

	public List<PersonTypeResponse> getTypes() {
		return super.findAll().stream().map(p -> new PersonTypeResponse(p)).collect(Collectors.toList());
	}

}
