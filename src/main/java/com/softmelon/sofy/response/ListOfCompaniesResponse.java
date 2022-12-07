package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CompanyDTO;

import lombok.Data;

@Data
public class ListOfCompaniesResponse {
	
	private Long id;
	
	private String name;
	
	public ListOfCompaniesResponse(CompanyDTO dto) {
		id = dto.getId();
		name = dto.getName();
	}
}
