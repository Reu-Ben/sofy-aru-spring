package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.PaymentTermsDTO;
import com.softmelon.sofy.model.PaymentTerms;

@Mapper(componentModel = "spring")
public interface PaymentTermsMapper extends IMapper<PaymentTerms, PaymentTermsDTO>{
    
}
