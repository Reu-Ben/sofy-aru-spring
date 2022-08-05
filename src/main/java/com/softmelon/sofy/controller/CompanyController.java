package com.softmelon.sofy.controller;


import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.CompanyService;

@RestController
@RequestMapping("/api/v1/companies")
@CrossOrigin("*")
public class CompanyController extends AbstractController<CompanyDTO, Company, CompanyService >{


}