package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ClientTypesDTO;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.ClientTypeResponse;
import com.softmelon.sofy.response.CompanyListResponse;
import com.softmelon.sofy.staticEnum.NumOfEmployeesEnum;
import com.softmelon.sofy.staticEnum.clientTypeEnum;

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

	@Autowired
	private ClientTypesService clientTypeService;

	public List<CompanyListResponse> getAllCompanies() {
		return super.findAll().stream().map(company -> new CompanyListResponse(company)).collect(Collectors.toList());
	}

	public CompanyDTO findByProjectId(Long id) {
		return super.mapper.toDTO(companyRepository.findByProjectsId(id));
	}

	public void createCompany(CreateCompanyRequest request) {
		CompanyDTO company = new CompanyDTO();
		List<ClientTypesDTO> clientTypes = new ArrayList<>();
		request.getClientTypeIds().forEach(id -> {
			clientTypes.add(clientTypeService.read(id));
		});
		company.setName(request.getName());
		company.setMunicipality(request.getMunicipality());
		company.setEmail(request.getEmail());
		company.setNpa(request.getNpa());
		company.setOfficePhone(request.getOfficePhone());
		company.setClientType(clientTypes);
		company.setSector(sectorService.read(request.getSectorId()));
		company.setCode(request.getCode());
		company.setSubject(request.getSubject());
		company.setNumberOfEmployees(request.getNumberOfEmployees());
		company.setAruReferee(userService.read(request.getAruRefereeId()));
		company.setCountry(countryService.read(request.getNation()));
		company.setNotes(request.getNotes());
		company.setNoTouch(request.getNoTouch());
		company.setAddress(request.getAddress());
		company.setWeb(request.getWeb());
		super.create(company);
	}

	public void update(CreateCompanyRequest request, Long id) {
		CompanyDTO company = super.read(id);
		List<ClientTypesDTO> clientTypes = new ArrayList<>();
		request.getClientTypeIds().forEach(iD -> {
			clientTypes.add(clientTypeService.read(iD));
		});
		company.setName(request.getName());
		company.setMunicipality(request.getMunicipality());
		company.setEmail(request.getEmail());
		company.setNpa(request.getNpa());
		company.setOfficePhone(request.getOfficePhone());
		company.setClientType(clientTypes);
		company.setSector(sectorService.read(request.getSectorId()));
		company.setCode(request.getCode());
		company.setSubject(request.getSubject());
		company.setNumberOfEmployees(request.getNumberOfEmployees());
		company.setAruReferee(userService.read(request.getAruRefereeId()));
		company.setCountry(countryService.read(request.getNation()));
		company.setNotes(request.getNotes());
		company.setNoTouch(request.getNoTouch());
		company.setAddress(request.getAddress());
		company.setWeb(request.getWeb());
		super.update(company);
	}

	public List<ClientTypeResponse> getClientTypes() {
		List<ClientTypeResponse> types = new ArrayList<>();
		Long i = 1L;
		for (clientTypeEnum y : clientTypeEnum.class.getEnumConstants()) {
			types.add(new ClientTypeResponse(i, y.toString()));
			i++;
		}
		return types;
	}

	public Map<String, String> getNumberOfEmployees() {
		Map<String, String> employees = new HashMap<>();
		employees.put("1-10", NumOfEmployeesEnum.oneToTen.toString());
		employees.put("10-50", NumOfEmployeesEnum.tenToFifty.toString());
		employees.put("50-100", NumOfEmployeesEnum.fiftyToHundred.toString());
		employees.put("100 + ", NumOfEmployeesEnum.hundredPlus.toString());
		return employees;
	}
}