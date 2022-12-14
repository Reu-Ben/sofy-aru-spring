package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreateInvoiceRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.InvoiceService;

@RestController
@RequestMapping("/api/v1/invoices")
public class InvoiceController {

	@Autowired
	private InvoiceService invoiceService;

	@PostMapping("/create")
	public ResponseEntity<?> createInvoice(@RequestBody CreateInvoiceRequest req) {
		invoiceService.save(req);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/edit/{id}")
	public ResponseEntity<?> editInvoice(@PathVariable("id") Long id, @RequestBody CreateInvoiceRequest req) {
		invoiceService.update(req, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(invoiceService.findAllCards());
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> read(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(invoiceService.getInvoiceById(id));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Long id) {
		invoiceService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}