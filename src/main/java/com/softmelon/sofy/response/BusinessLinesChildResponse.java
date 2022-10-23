package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.BusinessLineDTO;

import lombok.Data;

@Data
public class BusinessLinesChildResponse {

	private Long id;

	private String line;

	public BusinessLinesChildResponse(BusinessLineDTO dto) {
		id = dto.getId();
		line = dto.getBusinessLine();
	}
}
