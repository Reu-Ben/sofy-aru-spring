package com.softmelon.sofy.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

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
import com.softmelon.sofy.request.CompanyFileDataMigrationRequest;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.service.CompanyService;

@RequestMapping("/api/v1/migration")
@RestController
public class DataMigrationController {

	@Autowired
	private CompanyService companyService;

	@PostMapping("/companies")
	public ResponseEntity<?> migrateCompanies(@RequestBody CompanyFileDataMigrationRequest req)
			throws StreamReadException, DatabindException, IOException {

		return ResponseEntity.status(HttpStatus.OK).body(migrateCompanies(req.getFilePath()));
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

}
