package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateInvoiceLineRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.InvoiceLinesService;

@RestController
@RequestMapping("/api/v1/invoice-line")
@CrossOrigin("*")
public class InvoiceLineController {

	@Autowired
	private InvoiceLinesService invoiceLinesService;

	@PostMapping("/create")
	public ResponseEntity<?> createInvoiceLine(@RequestBody CreateInvoiceLineRequest request) {
		
		System.out.println("THIS IS THE REQUEST OBJECT " + request.toString());
		invoiceLinesService.createInvoiceLine(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}
