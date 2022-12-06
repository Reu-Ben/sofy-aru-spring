package com.softmelon.sofy.service;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.Invoice;
import com.softmelon.sofy.request.CreateInvoiceRequest;

@Service
public class InvoiceService extends PublicService<Invoice, InvoiceDTO> {

	
	public void save(CreateInvoiceRequest req) {
		
	}
}
