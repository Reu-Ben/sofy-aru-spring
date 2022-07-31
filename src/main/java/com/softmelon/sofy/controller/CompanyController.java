package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.CompanyService;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@PostMapping("/company")
	public ResponseEntity<?> createComapy(@RequestBody CompanyDTO companyDTO) {
		return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(companyDTO));
	}

	@GetMapping("/{companyId}")
	public ResponseEntity<?> findById(@PathVariable("companyId") Long companyId) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.read(companyId));
	}

	@DeleteMapping("/{companyId}")
	public ResponseEntity<?> delete(@PathVariable("companyId") Long companyId) {
		companyService.delete(companyId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PutMapping()
	public ResponseEntity<?> updateCompany(@RequestBody CompanyDTO companyDTO) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.update(companyDTO));
	}

	@GetMapping("/companies")
	public ResponseEntity<?> getAllCompanies() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findAll());
	}
}