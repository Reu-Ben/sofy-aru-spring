package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.dto.CountryDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Country;
import com.softmelon.sofy.response.ListOfCoutrieResponse;

@Repository
public class CountryService extends PublicService<Country, CountryDTO> {

	public List<ListOfCoutrieResponse> findAllCountries() {
		return super.findAll().stream().sorted((c1, c2) -> c1.getName().compareTo(c2.getName()))
				.map(country -> new ListOfCoutrieResponse(country)).collect(Collectors.toList());
	}
}
