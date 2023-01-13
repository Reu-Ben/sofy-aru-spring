package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.response.ProfitAndLossResponse;

@Service
public class ProfisAndLossService {

	@Autowired
	private PersonService personService;

	@Autowired
	private CompanyService companyService;

	public List<ProfitAndLossResponse> findAll() {

		List<ProfitAndLossResponse> response = new ArrayList<>();

		personService.findAll().forEach(p -> {
			p.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, p.getName()));
			});
		});

		companyService.findAll().forEach(company -> {
			company.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, company.getName()));
			});
		});
		return response;
	}

}
