package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.BusinessLineDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.BusinessLine;
import com.softmelon.sofy.response.BusinessLinesChildResponse;

@Service
public class BusinessLineService extends PublicService<BusinessLine, BusinessLineDTO> {

	public List<BusinessLinesChildResponse> findBusinessLines() {
		return super.findAll().stream().map(bLine -> new BusinessLinesChildResponse(bLine)).collect(Collectors.toList());
	}
}