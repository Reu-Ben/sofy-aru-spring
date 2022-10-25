package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.model.Company;
import com.softmelon.sofy.model.Person;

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

	private Person person;

	private Company company;

}
