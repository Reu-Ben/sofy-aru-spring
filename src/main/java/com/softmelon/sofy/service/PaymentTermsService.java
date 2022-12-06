package com.softmelon.sofy.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.model.PaymentTerms;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.dto.PaymentTermsDTO;
import com.softmelon.sofy.request.CreatePaymentTermsRequest;
import com.softmelon.sofy.response.PaymentTermsResponse;

@Service
public class PaymentTermsService extends PublicService<PaymentTerms, PaymentTermsDTO> {


    // Create PaymentTerms
    public PaymentTermsResponse createPaymentTerms(CreatePaymentTermsRequest request){
        PaymentTermsDTO entityDTO = new PaymentTermsDTO();
        entityDTO.setType(request.getType());
        super.create(entityDTO);
        return new PaymentTermsResponse(entityDTO);

    }

    // Get all PaymentTerms
    public List<PaymentTermsResponse> findAllPaymentTermss(){
        return super.findAll().stream().map(entityDTO -> new PaymentTermsResponse(entityDTO)).collect(Collectors.toList());
    }

    // Get PaymentTerms by ID 
    public PaymentTermsResponse findPaymentTermsById(Long id){
        return new PaymentTermsResponse(super.read(id));
    }

    // Update
    public void updatePaymentTerms(Long id, CreatePaymentTermsRequest request){
        PaymentTermsDTO holder = super.read(id);
        holder.setType(request.getType());
        super.update(holder);
    }

    // Delete
    public void deletePaymentTerms(Long id){
        super.delete(id);
    }
}

