package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

	private Float tot;

	private Float thirdPartyCosts;

	private Float totalOfCollaborators;

	private Float hourCost;

	private Float totalWorkedHours;

	public List<ProfitAndLossResponse> findAll() {

		List<ProfitAndLossResponse> response = new ArrayList<>();

		personService.findAll().forEach(p -> {

			p.getProjects().forEach(project -> {

				List<TeamMemberDTO> teamMembers = this.teamMemberService.findAllByProjectId(project.getId());
				totalWorkedHours = 0F;

				response.add(new ProfitAndLossResponse(project, p.getSurname() + " " + p.getName(),
						calculateTotalOfAproject(project.getId(), null),
						calculateTotalOfAproject(project.getId(), true),
						calculateTotalOfAproject(project.getId(), false), this.getPartyCosts(project.getId()),
						calculateProjectCollaboratorsCost(teamMembers), teamMembers, totalWorkedHours));
			});
		});

		companyService.findAll().forEach(company -> {
			company.getProjects().forEach(project -> {

				List<TeamMemberDTO> teamMembers = this.teamMemberService.findAllByProjectId(project.getId());
				totalWorkedHours = 0F;

				response.add(new ProfitAndLossResponse(project, company.getName(),
						calculateTotalOfAproject(project.getId(), null),
						calculateTotalOfAproject(project.getId(), true),
						calculateTotalOfAproject(project.getId(), false), this.getPartyCosts(project.getId()),
						calculateProjectCollaboratorsCost(teamMembers), teamMembers, totalWorkedHours));

			});
		});

		return response.stream().sorted((val, val1) -> val1.getProjectId().compareTo(val.getProjectId()))
				.collect(Collectors.toList());

	}

	private Float getPartyCosts(Long ProjectId) {
		thirdPartyCosts = 0F;

		partyService.findAllByProjectId(ProjectId).forEach(party -> {
			thirdPartyCosts += party.getCost() != null ? party.getCost() : 0F;
		});
		return (thirdPartyCosts);
	}

	private Float calculateTotalOfAproject(Long projectid, Boolean isPaid) {
		tot = 0f;
		List<InvoiceDTO> inv = invoiceService.findAllByProjectId(projectid);

		inv.forEach(invoice -> {
			if (isPaid == null) {
				invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
					tot += calculateByDiscount(line.getCost(), line.getInvoice().getDiscount());
				});
			} else if (invoice.getIsPaid() == isPaid) {
				invoiceLinesService.findAllByInvoiceId(invoice.getId()).forEach(line -> {
					tot += calculateByDiscount(line.getCost(), line.getInvoice().getDiscount());
				});
			}
		});
		return tot;
	}

	private Float calculateByDiscount(Float total, Float discount) {

		total = total == null ? 0 : total;
		discount = discount == null ? 0 : discount;

		return total - (total * discount / 100);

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
						this.totalWorkedHours += timeLine.getHours() + (timeLine.getMins() / 100);
						totalOfCollaborators += (hourCost * timeLine.getHours())
								+ (hourCost * (timeLine.getMins() / 100));
					});
		});
		return totalOfCollaborators;
	}

}
