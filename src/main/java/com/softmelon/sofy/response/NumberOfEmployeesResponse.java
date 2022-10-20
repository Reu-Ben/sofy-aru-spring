package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.NumberOfEmployeesDTO;

import lombok.Data;

@Data
public class NumberOfEmployeesResponse {

	private Long id;

	private String name;

	public NumberOfEmployeesResponse(NumberOfEmployeesDTO dto) {
		id = dto.getId();
		name = dto.getNumber();
	}
}
