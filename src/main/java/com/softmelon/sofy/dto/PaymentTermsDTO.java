package com.softmelon.sofy.dto;

import java.util.*;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;

@Data
public class PaymentTermsDTO extends AuditDTO {

    private Long id;

    String type;
        
}
