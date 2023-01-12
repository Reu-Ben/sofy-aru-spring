package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.dto.TeamMemberDTO;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;

@Data
public class InvoiceDocResponse {

	private String greeting;

	private String invoiceReferee;

	private String societa;

	private String via;

	private String cita;

	private String cap;

	private String docDate;

	private String aruReferee;

	private String project_number;

	private String teamMembers;

	public InvoiceDocResponse(InvoiceDTO invoice, CompanyDTO company, List<TeamMemberDTO> teamMembers) {
		greeting = invoice.getProject().getRefereeSex().equals(SexEnum.MALE) ? "Egregio Signor" : "Egregio Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.societa = company.getName();
		cap = company.getNpa();
		this.via = company.getAddress();
		this.cita = company.getMunicipality();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);
		System.out.println("ARU REFEREE " + company.getAruReferee());
		aruReferee = company.getAruReferee().getInitials();
		project_number = invoice.getProject().getProjectId();
		this.teamMembers = getTeamMembers(teamMembers);
	}

	public InvoiceDocResponse(InvoiceDTO invoice, PersonDTO person, List<TeamMemberDTO> teamMembers) {
		greeting = person.getSex().equals(SexEnum.MALE) ? "Egregio Signor" : "Egregio Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.via = person.getResidenceAddress();
		this.cita = person.getMunicipality();
		cap = person.getNpa();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);
		project_number = invoice.getProject().getProjectId();
		aruReferee = "N/A";
		this.teamMembers = getTeamMembers(teamMembers);
	}

	private String getTeamMembers(List<TeamMemberDTO> teamMembers) {
		String toRet = "";
		for (TeamMemberDTO t : teamMembers) {
			toRet += t.getMember().getInitials() + ", ";
		}
		return toRet;
	}

}