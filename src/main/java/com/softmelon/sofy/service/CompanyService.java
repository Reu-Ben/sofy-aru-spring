package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.ClientTypesDTO;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.PersonBelonginListDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.ProjectDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.request.CreateClientTypeRequest;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.ClientTypeResponse;
import com.softmelon.sofy.response.CompanyListResponse;
import com.softmelon.sofy.response.CompanyResponse;
import com.softmelon.sofy.response.ListOfCompaniesResponse;
import com.softmelon.sofy.response.NumberOfEmployeesResponse;
import com.softmelon.sofy.response.PersonRefereeInformationResonse;
import com.softmelon.sofy.response.ProjectCardsResponse;
import com.softmelon.sofy.response.SystemClientsResponseV1;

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

	@Autowired
	private PersonBelonginListService belongingListService;

	@Autowired
	private PersonRefereeDetailsService detailsService;

	@Autowired
	private PersonService personService;

	@Autowired
	private NumberOfEmployeesService numberOfEmployeesService;

	@Cacheable("companies")
	public List<CompanyListResponse> getAllCompanies() {
		return super.findAll().stream().map(company -> new CompanyListResponse(company))
				.sorted((val, val1) -> val.getName().compareTo(val1.getName())).collect(Collectors.toList());
	}

	public List<CompanyListResponse> getAllCompaniesWithActiveProjects() {
		return super.findAll().stream().filter(company -> hasActiveProjects(company))
				.map(company -> new CompanyListResponse(company))
				.sorted((val, val1) -> val.getName().compareTo(val1.getName())).collect(Collectors.toList());
	}

	public Boolean hasActiveProjects(CompanyDTO company) {
		return company.getProjects().stream().anyMatch(ProjectDTO::getIsActive);
	}

	public List<CompanyListResponse> getAllCompaniesWithProjects() {
		return super.findAll().stream().filter(company -> hasProjects(company))
				.map(company -> new CompanyListResponse(company))
				.sorted((val, val1) -> val.getName().compareTo(val1.getName())).collect(Collectors.toList());
	}

	public Boolean hasProjects(CompanyDTO company) {
		return company.getProjects() != null && !company.getProjects().isEmpty();
	}

	public List<CompanyListResponse> findAllByBelongingListId(Long id) {
		return companyRepository.findAllByBelongingListId(id).stream()
				.map(company -> new CompanyListResponse(super.mapper.toDTO(company))).collect(Collectors.toList());
	}

	public CompanyDTO findByProjectId(Long id) {
		return super.mapper.toDTO(companyRepository.findByProjectsId(id));
	}

	@CacheEvict(value = { "companies" }, allEntries = true)
	public void createCompany(CreateCompanyRequest request) {
		CompanyDTO company = new CompanyDTO();
		List<ClientTypesDTO> clientTypes = new ArrayList<>();
		List<PersonBelonginListDTO> belongingLists = new ArrayList<>();

		if (request.getClientTypeIds() != null) {
			request.getClientTypeIds().forEach(id -> {
				clientTypes.add(clientTypeService.read(id));
			});
		}
		int size = super.findAll().size();
		if (request.getBelongingListIds() != null) {
			request.getBelongingListIds().forEach(id -> {
				belongingLists.add(belongingListService.read(id));
			});
		}

		company.setName(request.getName());
		company.setMunicipality(request.getMunicipality());
		company.setEmail(request.getEmail());
		company.setNpa(request.getNpa());
		company.setOfficePhone(request.getOfficePhone());
		company.setClientType(clientTypes);
		if (request.getSectorId() != null) {
			company.setSector(sectorService.read(request.getSectorId()));

		}
		if (request.getNumberOfEmployeesId() != null) {
			company.setNumberOfEmployees(numberOfEmployeesService.read(request.getNumberOfEmployeesId()));
		}
		if (request.getAruRefereeId() != null) {
			company.setAruReferee(userService.read(request.getAruRefereeId()));
		}
		if (request.getNation() != null) {
			company.setCountry(countryService.read(request.getNation()));
		}
		company.setNotes(request.getNotes());
		company.setNoTouch(request.getNoTouch());
		company.setIsActive(request.getIsActive());
		company.setAddress(request.getAddress());
		company.setWeb(request.getWeb());
		company.setCode(String.valueOf(size > 0 ? size : 1));
		company.setBelongingList(belongingLists);
		super.create(company);
	}

	private void cleanBeforeUpdate(CompanyDTO company) {
		company.getClientType().clear();
		company.getBelongingList().clear();
		super.update(company);
	}

	@CacheEvict(value = { "companies" }, allEntries = true)
	public void update(CreateCompanyRequest request, Long id) {
		CompanyDTO company = super.read(id);
		cleanBeforeUpdate(company);
		List<PersonBelonginListDTO> belongingLists = new ArrayList<>();

		List<ClientTypesDTO> clientTypes = new ArrayList<>();
		request.getClientTypeIds().forEach(iD -> {
			clientTypes.add(clientTypeService.read(iD));
		});

		request.getBelongingListIds().forEach(ids -> {
			belongingLists.add(belongingListService.read(ids));
		});
		company.setName(request.getName());
		company.setMunicipality(request.getMunicipality());
		company.setEmail(request.getEmail());
		company.setNpa(request.getNpa());
		company.setOfficePhone(request.getOfficePhone());
		company.setClientType(clientTypes);
		company.setIsActive(request.getIsActive());
		company.setNoTouch(request.getNoTouch());
		if (request.getSectorId() != null) {
			company.setSector(sectorService.read(request.getSectorId()));

		}
		if (request.getNumberOfEmployeesId() != null) {
			company.setNumberOfEmployees(numberOfEmployeesService.read(request.getNumberOfEmployeesId()));
		}

		if (request.getAruRefereeId() != null) {
			company.setAruReferee(userService.read(request.getAruRefereeId()));
		}

		if (request.getNation() != null) {
			company.setCountry(countryService.read(request.getNation()));

		}
		company.setNotes(request.getNotes());
		company.setAddress(request.getAddress());
		company.setWeb(request.getWeb());
		company.setBelongingList(belongingLists);
		super.update(company);
	}

	public List<ClientTypeResponse> getClientTypes() {
		return clientTypeService.findAll().stream().map(client -> new ClientTypeResponse(client))
				.collect(Collectors.toList());
	}

	public List<NumberOfEmployeesResponse> getNumberOfEmployees() {
		return numberOfEmployeesService.findAll().stream().map(n -> new NumberOfEmployeesResponse(n))
				.collect(Collectors.toList());
	}

	public List<ProjectCardsResponse> findProjectsByCompanyId(Long id) {
		CompanyDTO company = super.read(id);
		return company.getProjects().stream()
				.map(project -> new ProjectCardsResponse(project, company.getName(),
						personService.findNumberOfPeopleOnAProject(project.getId()), null))
				.collect(Collectors.toList());
	}

	public List<SystemClientsResponseV1> findAllClientsInSystem() {
		List<SystemClientsResponseV1> clients = new ArrayList<>();
		clients.addAll(super.findAll().stream().map(company -> new SystemClientsResponseV1(company))
				.collect(Collectors.toList()));
		for (PersonDTO person : personService.findAll()) {
			person.getType().forEach(type -> {
				if (type.getType().trim().equals("CLIENT")) {
					clients.add(new SystemClientsResponseV1(person));
				}
			});
		}
		return clients;
	}

	public void createClientType(CreateClientTypeRequest req) {
		if (req.getReq() == null || req.getReq().length() == 0) {
			throw new ResourceNotFoundException("Please specify a name");
		}
		ClientTypesDTO type = new ClientTypesDTO();
		type.setType(req.getReq());
		clientTypeService.create(type);
	}

	public void updateClientType(CreateClientTypeRequest req, Long id) {
		if (req.getReq() == null || req.getReq().length() == 0) {
			throw new ResourceNotFoundException("Please specify a name");
		}
		ClientTypesDTO type = clientTypeService.read(id);
		type.setType(req.getReq());
		clientTypeService.create(type);
	}

	public CompanyResponse findCompanyById(Long id) {

		CompanyDTO company = super.read(id);
		List<PersonRefereeInformationResonse> referee = detailsService.findAllByCompanyId(id).stream()
				.map(d -> new PersonRefereeInformationResonse(d))
				.sorted((val, val1) -> val.getRefereeFullName().compareTo(val1.getRefereeFullName()))
				.sorted(Comparator.comparing(PersonRefereeInformationResonse::getIsWorking, Comparator.naturalOrder()))
				.collect(Collectors.toList());

		return new CompanyResponse(company, referee);
	}

	public List<ListOfCompaniesResponse> getAllActiveCompaniesDropDown() {
		return super.findAll().stream().filter(c -> parseCompanyActive(c)).map(c -> new ListOfCompaniesResponse(c))
				.sorted((val, val1) -> val.getName().compareTo(val1.getName())).collect(Collectors.toList());
	}

	private boolean parseCompanyActive(CompanyDTO company) {
		if (Objects.isNull(company.getIsActive())) {
			return false;
		}
		return company.getIsActive();
	}
}