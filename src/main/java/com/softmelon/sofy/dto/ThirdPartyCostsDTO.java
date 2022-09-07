package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ThirdPartyCostsDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private Date date;

	private String cost;

	private String notes;

	private CompanyDTO thirdParty;
}