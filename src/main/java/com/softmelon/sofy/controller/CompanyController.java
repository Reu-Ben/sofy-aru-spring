package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateClientTypeRequest;
import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.CompanyService;
import com.softmelon.sofy.service.ProjectService;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/companies")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private ProjectService projectService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllCompanies());
	}

	@GetMapping("/findAll-with-active-projects")
	public ResponseEntity<?> getAllCompaniesWithActiveProjects() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllCompaniesWithActiveProjects());
	}

	@GetMapping("/findAll-with-projects")
	public ResponseEntity<?> getAllCompaniesWithProjects() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllCompaniesWithProjects());
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CreateCompanyRequest request) {
		companyService.createCompany(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/clientTypes")
	public ResponseEntity<?> getClientTypes() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getClientTypes());
	}

	@GetMapping("/numberOfEmployees")
	public ResponseEntity<?> getNumberOfEmployees() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getNumberOfEmployees());
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findCompanyById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findCompanyById(id));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateCompany(@PathVariable("id") Long id, @RequestBody CreateCompanyRequest request) {
		companyService.update(request, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteCompany(@PathVariable("id") Long id) {
		projectService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/{id}/getProjects")
	public ResponseEntity<?> findCompanyProjects(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findProjectsByCompanyId(id));
	}

	@GetMapping("/getAllClients")
	public ResponseEntity<?> findAllClientsInSystem() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findAllClientsInSystem());
	}

	@PostMapping("/create-client-type")
	public ResponseEntity<?> createClientType(@RequestBody CreateClientTypeRequest req) {
		companyService.createClientType(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/update-client-type/{id}")
	public ResponseEntity<?> updateClientType(@RequestBody CreateClientTypeRequest req, @PathVariable("id") Long id) {
		companyService.updateClientType(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/belonging-list/{id}")
	public ResponseEntity<?> findAllCompaniesByBelongingListId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.findAllByBelongingListId(id));
	}

	@GetMapping("/active_dropdown")
	public ResponseEntity<?> active_dropdown() {
		return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllActiveCompaniesDropDown());
	}
}