package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.response.CompanyListResponse;

@Service
public class CompanyService extends PublicService<Company, CompanyDTO> {

	public List<CompanyListResponse> getAllCompanies() {
		return super.findAll().stream().map(company -> new CompanyListResponse(company)).collect(Collectors.toList());
	}
}