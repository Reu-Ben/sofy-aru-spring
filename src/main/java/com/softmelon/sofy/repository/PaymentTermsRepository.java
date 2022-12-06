package com.softmelon.sofy.repository;

import org.springframework.stereotype.Repository;

import com.softmelon.sofy.generics.repository.GenericRepository;
import com.softmelon.sofy.model.PaymentTerms;

@Repository
public interface PaymentTermsRepository extends GenericRepository<PaymentTerms> {
    
}
