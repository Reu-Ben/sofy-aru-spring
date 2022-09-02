package com.softmelon.sofy.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.service.CompanyService;
import com.softmelon.sofy.service.MandateService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/companies")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private MandateService mandateService;

	@PostMapping()
	public ResponseEntity<?> createCompany(@RequestBody CreateCompanyRequest createCompanyRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(createCompanyRequest));
	}

	@GetMapping("")
	public ResponseEntity<?> getAllCompanies() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findAll());
	}

	@GetMapping("/{companyId}")
	public ResponseEntity<?> getCompany(@PathVariable("companyId") Long companyId) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.read(companyId));
	}

	@PatchMapping("/{companyId}")
	public ResponseEntity<?> updateCompany(@PathVariable("companyId") Long companyId,
			@RequestBody Map<String, Object> updateRequest) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.updateCompany(companyId, updateRequest));
	}

	@DeleteMapping("/{companyId}")
	public void deleteCompany(@PathVariable("companyId") Long companyId) {
		companyService.delete(companyId);
	}

	@GetMapping("/test")
	public ResponseEntity<?> getMandate() {
		return ResponseEntity.ok(mandateService.findAll());
	}
}
