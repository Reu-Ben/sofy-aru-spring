package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CountryDTO;

import lombok.Data;

@Data
public class ListOfCoutrieResponse {

	private Long id;

	private String name;

	public ListOfCoutrieResponse(CountryDTO country) {
		id = country.getId();
		name = country.getName();
	}
}
