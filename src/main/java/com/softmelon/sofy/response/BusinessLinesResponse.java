package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.BusinessLineTypeDTO;

import lombok.Data;

@Data
public class BusinessLinesResponse {

	private Long typeId;

	private String businessType;

	private List<BusinessResponse> businessLines;

	public BusinessLinesResponse(BusinessLineTypeDTO businessLine) {
		typeId = businessLine.getId();
		businessType = businessLine.getType();
		businessLines = businessLine.getBusinessLine().stream().map(business -> new BusinessResponse(business))
				.collect(Collectors.toList());

	}
}
