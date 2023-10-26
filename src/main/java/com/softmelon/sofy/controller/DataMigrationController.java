package com.softmelon.sofy.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.ContiguousSet;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.repository.CompanyRepository;
import com.softmelon.sofy.request.CompanyFileDataMigrationRequest;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.request.CreatePersonRequest;
import com.softmelon.sofy.service.CompanyService;
import com.softmelon.sofy.service.PersonService;

@RequestMapping("/api/v1/migration")
@RestController
public class DataMigrationController {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private PersonService personService;

	@Autowired
	private CompanyRepository companyRepo;

	@PostMapping("/companies")
	public ResponseEntity<?> migrateCompanies(@RequestBody CompanyFileDataMigrationRequest req)
			throws StreamReadException, DatabindException, IOException {
		migrateCompanies(req.getFilePath());
		return ResponseEntity.status(HttpStatus.OK).body(true);
	}

	@PostMapping("/people")
	public ResponseEntity<?> migratePeople(@RequestBody CompanyFileDataMigrationRequest req)
			throws StreamReadException, DatabindException, IOException {
		migratePeople(req.getFilePath());
		return ResponseEntity.status(HttpStatus.OK).body(true);
	}

	@Transactional(rollbackOn = RuntimeException.class) // You can specify more specific exceptions
	private List<CreatePersonRequest> migratePeople(String jsonPath)
			throws StreamReadException, DatabindException, IOException {

		File file = new File(jsonPath);
		ObjectMapper mapper = new ObjectMapper();
		List<CreatePersonRequest> request = mapper.readValue(file, new TypeReference<List<CreatePersonRequest>>() {
		});

		for (CreatePersonRequest r : request) {
			try {
				System.out.println(" SAVING : " + r.getName());
				setCompanyIdsOnRefereeRequestObj(r);
				personService.createPerson(r);
			} catch (Exception e) {
				continue;
			}
		}

		return request;
	}

	@Transactional(rollbackOn = RuntimeException.class) // You can specify more specific exceptions
	private List<CreateCompanyRequest> migrateCompanies(String jsonPath)
			throws StreamReadException, DatabindException, IOException {

		File file = new File(jsonPath);
		ObjectMapper mapper = new ObjectMapper();
		List<CreateCompanyRequest> request = mapper.readValue(file, new TypeReference<List<CreateCompanyRequest>>() {
		});

		request.forEach(r -> companyService.createCompany(r));

		return request;
	}

	private void setCompanyIdsOnRefereeRequestObj(CreatePersonRequest req) {
		if (req.getRefereeInformation() != null) {
			req.getRefereeInformation().forEach(ref -> {
				ref.setCompanyId(findCompanyIdByCompanyName(ref.getCompanyName()));
			});
		}
	}

	private Long findCompanyIdByCompanyName(String companyName) {
		Optional<List<Company>> c = companyRepo.findByName(companyName);
		if (c.isPresent()) {
			if (c.get().size() > 0) {
				return c.get().get(0).getId();
			}
		}
		return null;
	}

}
