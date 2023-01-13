package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.response.ProfitAndLossResponse;

@Service
public class ProfisAndLossService {

	@Autowired
	private PersonService personService;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private InvoiceLinesService invoiceLinesService;

	@Autowired
	private InvoiceService invoiceService;

	private Float tot = 0f;

	public List<ProfitAndLossResponse> findAll() {

		List<ProfitAndLossResponse> response = new ArrayList<>();

		personService.findAll().forEach(p -> {
			p.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, p.getName(),
								calculateTotalOfAproject(project.getId(), null),
								calculateTotalOfAproject(project.getId(), true),
								calculateTotalOfAproject(project.getId(), false)));
			});
		});

		companyService.findAll().forEach(company -> {
			company.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, company.getName(),
						calculateTotalOfAproject(project.getId(), null),
						calculateTotalOfAproject(project.getId(), true),
						calculateTotalOfAproject(project.getId(), false)));

			});
		});
		return response;
	}

	private Float calculateTotalOfAproject(Long projectid, Boolean isPaid) {
		tot = 0f;
		List<InvoiceDTO> inv = invoiceService.findAllByProjectId(projectid);

		inv.forEach(invoice -> {
			if(isPaid == null) {
				invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
					tot += line.getCost();
				});
			}else
				if (invoice.getIsPaid() == isPaid ) {
					invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
						tot += line.getCost();
					});
				}
		});
		return tot;
	}

}
