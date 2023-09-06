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

	private String greetings;

	private String terminePagamentoFattura; // 30 giorni netto

	private String invoiceNumber;

	private Boolean isCompany;

	private String object;

	private String aruRefAndPM;

	public InvoiceDocResponse(InvoiceDTO invoice, CompanyDTO company, List<TeamMemberDTO> teamMembers) {
		isCompany = true;
		greeting = invoice.getProject().getRefereeSex().equals(SexEnum.MALE) ? "Egregio Signore" : "Gentile Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.societa = company.getName();
		cap = company.getNpa();
		invoiceNumber = invoice.getUId();
		this.via = company.getAddress();
		this.cita = company.getMunicipality();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);
		if (company.getAruReferee() != null) {
			aruReferee = company.getAruReferee().getInitials();
			aruRefAndPM = company.getAruReferee().getInitials() + "/";
			if (invoice.getProject().getProjectManager() != null) {
				aruRefAndPM += invoice.getProject().getProjectManager().getInitials();
			}
		}
		project_number = invoice.getProject().getProjectId();
		this.teamMembers = getTeamMembers(teamMembers, invoice.getProject().getProjectManager().getInitials());
		greetings = "Lieti di contribuire al successo della vostra azienda";
		if (invoice.getPaymentTerms() != null) {
			if (!invoice.getPaymentTerms().getType().contains("Ricezione Fattura")) {
				terminePagamentoFattura = invoice.getPaymentTerms().getType() + " giorni netto";
			} else {
				terminePagamentoFattura = invoice.getPaymentTerms().getType();
			}
		}

		object = invoice.getObject();

	}

	public InvoiceDocResponse(InvoiceDTO invoice, PersonDTO person, List<TeamMemberDTO> teamMembers) {
		isCompany = false;
		greeting = invoice.getProject().getRefereeSex().equals(SexEnum.MALE) ? "Egregio Signore" : "Gentile Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.via = person.getResidenceAddress();
		this.societa = "";
		this.cita = person.getMunicipality();
		cap = person.getNpa();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);
		project_number = invoice.getProject().getProjectId();
		if (person.getAruReferee() != null) {
			aruReferee = person.getAruReferee().getInitials();
			aruRefAndPM = person.getAruReferee().getInitials() + "/";
			if (invoice.getProject().getProjectManager() != null) {
				aruRefAndPM += invoice.getProject().getProjectManager().getInitials();
			}
		}
		this.teamMembers = getTeamMembers(teamMembers, invoice.getProject().getProjectManager().getInitials());
		greetings = "Lieti di contribuire al vostro successo";
		if (invoice.getPaymentTerms() != null) {
			if (!invoice.getPaymentTerms().getType().contains("Ricezione Fattura")) {
				terminePagamentoFattura = invoice.getPaymentTerms().getType() + " giorni netto";
			} else {
				terminePagamentoFattura = invoice.getPaymentTerms().getType();
			}
		}

		invoiceNumber = invoice.getUId();

		object = invoice.getObject();
	}

	private String getTeamMembers(List<TeamMemberDTO> teamMembers, String pm) {
		String toRet = "";
		System.out.println("PROJECT MANAGERS : " + pm);

		for (TeamMemberDTO t : teamMembers) {
			System.out.println("TEAM MEMBERS  :" + t.getMember().getInitials());
			if (t.getMember().getInitials() != null) {
				if (!t.getMember().getInitials().trim().toLowerCase().equals(pm.trim().toLowerCase())) {
					toRet += t.getMember().getInitials() + ",";
				}
			}

		}

		if (!toRet.isEmpty())
			return toRet.substring(0, toRet.length() - 1);
		return toRet;
	}
}