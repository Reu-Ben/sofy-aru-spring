package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.CompanyListResponse;

@Service
public class CompanyService extends PublicService<Company, CompanyDTO> {

	@Autowired
	private CompanyRepository companyRepository;

	@Autowired
	private UserService userService;

	@Autowired
	private CountryService countryService;

	@Autowired
	private SectorService sectorService;

	public List<CompanyListResponse> getAllCompanies() {
		return super.findAll().stream().map(company -> new CompanyListResponse(company)).collect(Collectors.toList());
	}

	public CompanyDTO findByProjectId(Long id) {
		return super.mapper.toDTO(companyRepository.findByProjectsId(id));
	}

	public void createCompany(CreateCompanyRequest request) {
		CompanyDTO company = new CompanyDTO();
		company.setName(request.getName());
		company.setMunicipality(request.getMunicipality());
		company.setEmail(request.getEmail());
		company.setNpa(request.getNpa());
		company.setOfficePhone(request.getOfficePhone());
		company.setClientTypeEnum(request.getClientType());
		company.setSector(sectorService.read(request.getSectorId()));
		company.setCode(request.getCode());
		company.setSubject(request.getSubject());
		company.setNumberOfEmployees(request.getNumberOfEmployees());
		company.setAruReferee(userService.read(request.getAruRefereeId()));
		company.setCountry(countryService.read(request.getCountryId()));
		company.setNotes(request.getNotes());
		company.setNoTouch(request.getNoTouch());
		company.setAddress(request.getAddress());
		super.create(company);
	}
}