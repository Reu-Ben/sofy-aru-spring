package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.MandateDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Mandate;
import com.softmelon.sofy.response.MandateResponse;

@Service
public class MandateService extends PublicService<Mandate, MandateDTO> {

	public List<MandateResponse> findAllMandates() {
		return super.findAll().stream().map(mandate -> new MandateResponse(mandate)).collect(Collectors.toList());
	}
}
