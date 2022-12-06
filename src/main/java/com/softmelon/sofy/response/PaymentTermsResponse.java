package com.softmelon.sofy.response;

import com.softmelon.sofy.dto.PaymentTermsDTO;
import lombok.Data;

@Data
public class PaymentTermsResponse {
    
    private Long id;

    String type;
    

    public PaymentTermsResponse(PaymentTermsDTO paymentterms){
        id = paymentterms.getId();
        type = paymentterms.getType();
    }
}
