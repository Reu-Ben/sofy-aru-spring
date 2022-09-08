package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.BusinessLineTypeDTO;

import lombok.Data;

@Data
public class BusinessLinesResponse {

	private Long id;

	private String businessType;

	public BusinessLinesResponse(BusinessLineTypeDTO businessLine) {
		id = businessLine.getId();
		businessType = businessLine.getType();
	}
}
