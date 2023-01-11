package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.CompanyDTO;
import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.PersonDTO;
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

	public InvoiceDocResponse(InvoiceDTO invoice, CompanyDTO company) {
		greeting = true ? "Egregio Signor" : "Egregio Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.societa = company.getName();
		cap = company.getNpa();
		this.via = company.getAddress();
		this.cita = company.getMunicipality();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);
	}

	public InvoiceDocResponse(InvoiceDTO invoice, PersonDTO person) {
		greeting = true ? "Egregio Signor" : "Egregio Signora";
		invoiceReferee = invoice.getProject().getInvoiceReferee();
		this.via = person.getResidenceAddress();
		this.cita = person.getMunicipality();
		cap = person.getNpa();
		docDate = invoice.getDocumentDate().toString().substring(0, 10);

	}

}
