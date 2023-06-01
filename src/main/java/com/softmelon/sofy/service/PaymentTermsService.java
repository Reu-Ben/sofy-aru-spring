package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.PaymentTermsDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.PaymentTerms;
import com.softmelon.sofy.request.CreatePaymentTermsRequest;
import com.softmelon.sofy.response.PaymentTermsResponse;

@Service
public class PaymentTermsService extends PublicService<PaymentTerms, PaymentTermsDTO> {

	// Create PaymentTerms
	public void createPaymentTerms(CreatePaymentTermsRequest request) {

		PaymentTermsDTO dto = new PaymentTermsDTO();
		dto.setType(request.getType());

		PaymentTermsDTO created = super.create(dto);

	}

	// Get all PaymentTerms
	public List<PaymentTermsResponse> findAllPaymentTermss() {
		return super.findAll().stream().map(entityDTO -> new PaymentTermsResponse(entityDTO))
				.collect(Collectors.toList());
	}

	// Get PaymentTerms by ID
	public PaymentTermsResponse findPaymentTermsById(Long id) {
		return new PaymentTermsResponse(super.read(id));
	}

	// Update
	public void updatePaymentTerms(Long id, CreatePaymentTermsRequest request) {
		PaymentTermsDTO dto = super.read(id);
		dto.setType(request.getType());
		super.update(dto);
	}

	// Delete
	public void deletePaymentTerms(Long id) {
		super.delete(id);
	}
}
