package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class PaymentRefereeDTO extends AuditDTO{
	
	private static final long serialVersionUID = 1L;

	private Long id;

	private String firstName;

	private String lastName;

	private SexEnum sex;
}
