package com.softmelon.sofy.controller;

import com.softmelon.sofy.request.CreateCompanyRequest;
import com.softmelon.sofy.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @PostMapping("")
    public ResponseEntity<?> createCompany(@RequestBody CreateCompanyRequest createCompanyRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(createCompanyRequest));
    }

    @GetMapping("")
    public ResponseEntity<?> getAllCompanies() {
        return ResponseEntity.status(HttpStatus.OK).body(companyService.getAllCompanies());
    }

    @GetMapping("/{companyId}")
    public ResponseEntity<?> getCompany(@PathVariable("companyId") Long companyId) {
        return ResponseEntity.status(HttpStatus.OK).body(companyService.getCompany(companyId));
    }

    @PatchMapping("/{companyId}")
    public ResponseEntity<?> updateCompany(@PathVariable("companyId") Long companyId, @RequestBody Map<String, Object> updateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(companyService.updateCompany(companyId, updateRequest));
    }

    @DeleteMapping("/{companyId}")
    public ResponseEntity<?> deleteCompany(@PathVariable("companyId") Long companyId) {
        return ResponseEntity.status(HttpStatus.OK).body(companyService.deleteCompany(companyId));
    }
}
