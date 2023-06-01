package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.CreatePaymentTermsRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.PaymentTermsService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/v1/payment-terms")
public class PaymentTermsController {

	@Autowired
	private PaymentTermsService paymenttermsservice;

	// GET all - Read all
	@GetMapping("/findAll")
	public ResponseEntity<?> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(paymenttermsservice.findAllPaymentTermss());
	}

	// GET one - Read one
	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(paymenttermsservice.findPaymentTermsById(id));
	}

	// POST - Create
	@PostMapping("/create")
	public ResponseEntity<?> create(
			@org.springframework.web.bind.annotation.RequestBody CreatePaymentTermsRequest request) {
		paymenttermsservice.createPaymentTerms(request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	// PUT - Update
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable("id") Long id,
			@org.springframework.web.bind.annotation.RequestBody CreatePaymentTermsRequest request) {
		paymenttermsservice.updatePaymentTerms(id, request);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	// DELETE - Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Long id) {
		paymenttermsservice.deletePaymentTerms(id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
}
