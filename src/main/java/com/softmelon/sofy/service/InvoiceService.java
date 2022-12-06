package com.softmelon.sofy.service;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Invoice;
import com.softmelon.sofy.request.CreateInvoiceRequest;

@Service
public class InvoiceService extends PublicService<Invoice, InvoiceDTO> {

	public void save(CreateInvoiceRequest req) {
		final InvoiceDTO invoice = new InvoiceDTO();
		invoice.setClientReferee(req.getClientReferee());
		invoice.setDocumentDate(req.getDocumentDate());
		invoice.setFooterNotes(req.getFooterNotes());
		invoice.setExpiryDate(req.getExpiryDate());
		invoice.setPaymentDate(req.getPaymentDate());
		invoice.setIsPaid(req.getIsPaid());
		invoice.setInternalNotes(req.getIntermediateClient());
		invoice.setIva7_percent(req.getIva7_percent());
		invoice.setIntermediateClient(req.getIntermediateClient());
		invoice.setObject(req.getObject());
	}
}
