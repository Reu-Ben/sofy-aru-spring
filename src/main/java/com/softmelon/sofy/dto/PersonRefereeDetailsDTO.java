package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class PersonRefereeDetailsDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private Date dateStart;

	private Date dateEnd;

	private String role;

	private PersonDTO person;

	private CompanyDTO company;

}
