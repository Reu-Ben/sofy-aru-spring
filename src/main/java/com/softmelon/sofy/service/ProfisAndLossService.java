package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.response.ProfitAndLossResponse;

@Service
public class ProfisAndLossService {

	@Autowired
	private PersonService personService;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private ProjectTimelineService projectTimelineService;

	@Autowired
	private InvoiceLinesService invoiceLinesService;

	@Autowired
	private TeamMemberService teamMemberService;

	@Autowired
	private ThirdPartyService partyService;

	@Autowired
	private HourlyCostService hourlyRateService;

	@Autowired
	private InvoiceService invoiceService;

	private Float tot = 0f;

	private Float thirdPartyCosts = 0f;

	private Float totalOfCollaborators;

	private Float hourCost = 0F;

	public List<ProfitAndLossResponse> findAll() {

		List<ProfitAndLossResponse> response = new ArrayList<>();

		personService.findAll().forEach(p -> {
			p.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, p.getSurname()+ " " + p.getName(),
						calculateTotalOfAproject(project.getId(), null),
						calculateTotalOfAproject(project.getId(), true),
						calculateTotalOfAproject(project.getId(), false), this.getPartyCosts(project.getId()),
						calculateProjectCollaboratorsCost(this.teamMemberService.findAllByProjectId(p.getId()))));
			});
		});

		companyService.findAll().forEach(company -> {
			company.getProjects().forEach(project -> {
				response.add(new ProfitAndLossResponse(project, company.getName(),
						calculateTotalOfAproject(project.getId(), null),
						calculateTotalOfAproject(project.getId(), true),
						calculateTotalOfAproject(project.getId(), false), this.getPartyCosts(project.getId()),
						calculateProjectCollaboratorsCost(this.teamMemberService.findAllByProjectId(project.getId()))));

			});
		});
		return response;
	}

	private Float getPartyCosts(Long ProjectId) {
		thirdPartyCosts = 0F;

		partyService.findAllByProjectId(ProjectId).forEach(party -> {
			thirdPartyCosts += party.getCost();
		});
		return (thirdPartyCosts);
	}

	private Float calculateTotalOfAproject(Long projectid, Boolean isPaid) {
		tot = 0f;
		List<InvoiceDTO> inv = invoiceService.findAllByProjectId(projectid);

		inv.forEach(invoice -> {
			if (isPaid == null) {
				invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
					tot += line.getCost();
				});
			} else if (invoice.getIsPaid() == isPaid) {
				invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
					tot += line.getCost();
				});
			}
		});
		return tot;
	}

	private Float calculateProjectCollaboratorsCost(List<TeamMemberDTO> member) {

		totalOfCollaborators = 0F;
		this.hourCost = 0F;

		member.forEach(teamMember -> {
			HourlyRateDTO dto = hourlyRateService.findByUserId(teamMember.getMember().getId());

			if (dto != null) {
				hourCost = Float.parseFloat(dto.getHourCost());
			}
			
			projectTimelineService
					.findAllByCollaboratorIdAndProjetId(teamMember.getMember().getId(), teamMember.getProject().getId())
					.forEach(timeLine -> {
						System.out.println("HOUR COST  : " + hourCost);
						System.out.println("\n \n TIMELINE S: " + (hourCost * timeLine.getHours())
								+ (hourCost * (timeLine.getMins() / 100)));
						
						
						totalOfCollaborators += (hourCost * timeLine.getHours())
								+ (hourCost * (timeLine.getMins() / 100));
					});
		});
		return totalOfCollaborators;
	}

}
